package final_ver;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.ArrayList;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;


public class Server 
{
    public final static int CLOSE_OPTION = -1;
    public final static int PLAYER_AI_OPTION = 0; 
    public final static int PLAYER_NET_OPTION = 1; 
          
    //private Controller controller;
    private int serverPort;
    private ServerSocket s;
    private JFrame win;
    private JTextArea output;
    private ArrayList<PlayerNet> clientList;
    private ArrayList<Game> games;
    private Game g;
    private int countPlayerNet;
    private int countGames;

    //יצירת השרת
    public void createServer()
    {
        clientList = new ArrayList();
        games = new ArrayList();
        countPlayerNet= 0;
        initServer();
        createGUI();
        listenToClient();
    }
    
    //מחפשת פורט פנוי
    private ServerSocket searchAvaiblePort() throws IOException
    {
        serverPort = 2000;
        while(serverPort < 30000)
        {
            try
            {
                return new ServerSocket(serverPort);
            }catch(IOException ex)
            {
                serverPort++;
                continue;
            }
        }
        throw new IOException("No free port.");
    }
    
    //מאתחלת את האובייקט שרת
    private void initServer()
    {
        try {
            s = searchAvaiblePort();
        } catch (IOException ex) {
            System.out.println("Server.initServer.");
        }
    }
    
    //יוצרת את הנראות של השרת
    private void createGUI() 
    {
        win = new JFrame();
        win.setTitle("SERVER");
        win.setSize(700,400);
        win.setLocationRelativeTo(null);
        win.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        output = new JTextArea();
        output.setEditable(false);
        output.setBackground(Color.BLACK);
        output.setForeground(Color.GREEN);
        output.setFont(new Font(Font.DIALOG_INPUT, Font.BOLD, 16));
        JScrollPane scroll = new JScrollPane(output, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        win.add(scroll,BorderLayout.CENTER);
        win.setVisible(true);
        
        try {
            log("SERVER start RUNNING on " + InetAddress.getLocalHost().getHostAddress() + ":" + serverPort + "\n");
        } catch (UnknownHostException ex) 
        {
            System.out.println("ERORR in Server.createGUI!");
        }
    }
    
    //ממתינה למשתמשים שרוצים להתחבר
    private void listenToClient()
    {
        Thread lisener = new Thread(new Runnable()
        {
            @Override
            public void run() 
            {
                while(true)
                { 
                    try
                    {
                        Socket socket = s.accept();
                        Socket socketCmd = s.accept();
                        handleClient(socket, socketCmd);
                        
                    } catch (IOException ex)
                    {
                        System.out.println("Server.listenToClient.");
                    }
                }
            }
        });
        lisener.setName("Listener");
        lisener.start();
    }
    
    //מטפלט במשתמשים שהתחברו
    private void handleClient(Socket socketToClient, Socket socketCmd)
    {         
        Thread read = new Thread(new Runnable() 
        {
            @Override
            public void run() 
            {
                AppSocket appSocetToClient = new AppSocket(socketToClient, socketCmd);
                log("Client CONNECTED from: " + appSocetToClient.getRemoteAddress() + "\n");
                
                PlayerNet player = addPlayerNet(appSocetToClient);
                player.getAppSocket().writeMessage(Message.Subjets.CHOOSE_TYPE_PLAYER_TO_PLAY);
                Message msgChoose = player.getAppSocket().readMessage();
                if(msgChoose != null)
                {
                    switch (msgChoose.getTypeOfPlayer())
                    {
                        case CLOSE_OPTION:
                            break;
                        case PLAYER_AI_OPTION:
                            startNewGameAI(player);
                            break;
                        case PLAYER_NET_OPTION:
                            PlayerNet p1 = searchPlayerToPlay(player.getID());
                            if(p1 != null)
                            {
                                startNewGameNet(p1, player);
                                break;
                            }
                            player.setStatus(Player.Status.WAIT_FOR_PARTNER);
                            player.getAppSocket().writeMessage(Message.Subjets.WAIT_TO_OTHER_PLAYER);
                    }
                }
                closeGame(player);
                System.out.println(clientList);
            }
        });
        read.setName("handleClient");
        read.start();
    }
    
    //סוגר את המשחק שהסתיים מוציא את המשתמשים
    private void closeGame(PlayerNet player)
    {
        player.getAppSocket().readMessageCmd();
        int index = searchGameInList(player.getGameID());
        if(index == -1)
        {
            removeClient(player.getID());
            return;
        }
        closeSecondPlyer(index, player.getID());
        games.get(index).closeGame();
        synchronized (games) 
        {
            games.remove(index);
            countGames--;
        }
        removeClient(player.getID());
    }
    
    //סוגר את המשתמש שלא התנתק
    private void closeSecondPlyer(int indexOfGame, String id)
    {
        int indexPlayer;
        if(isPlayer1(id))
        {
            indexPlayer = searchPlayerInList(games.get(indexOfGame).getIDPlayer2());
            if(indexPlayer == -1 || clientList.get(indexPlayer).getAppSocket().isClosed())
                return;
            clientList.get(indexPlayer).getAppSocket().writeMessage(new Message(Message.Subjets.TECHNICAL_WIN));
        }
        else
        {
            indexPlayer = searchPlayerInList(games.get(indexOfGame).getIDPlayer1());
            if(indexPlayer == -1 || clientList.get(indexPlayer).getAppSocket().isClosed())
                return;
            clientList.get(indexPlayer).getAppSocket().writeMessage(new Message(Message.Subjets.TECHNICAL_WIN));
        }  
    }
    
    //בודק איזה שחקן במשחק המשתמש הזה
    private boolean isPlayer1(String id)
    {
        for (int i = 0; i < games.size(); i++) 
            if(id.equals(games.get(i).getIDPlayer1()))
                return true;
        return false; 
    }
    
    //מחפש משחק ברשימה
    private int searchGameInList(String ID)
    {
        for (int i = 0; i < games.size(); i++)
            if(games.get(i).getId().equals(ID))
                return i;
        return -1;
    }
    
    //מוסיפה משתמש חדש לרשימת המשתמשים
    private PlayerNet addPlayerNet(AppSocket appSocket)
    {
        String id = "" + countPlayerNet++;
        PlayerNet p = new PlayerNet(appSocket, id);
        p.setStatus(Player.Status.NOT_DECLARED);
        synchronized(clientList)
        {
            clientList.add(p);
        }
        return p;
    }
    
    //מתחילה משחק חדש נגד המחשב
    private void startNewGameAI(PlayerNet player)
    {
        log("Client: " + player.getAppSocket().getRemoteAddress() + " START to Play with AI.\n");
        int index = searchPlayerInList(player.getID());
        if(index == -1)
        {
            System.out.println("Server.startNewGameAI. player not in list...");
            return;
        }
        setStatusOfPlayer(index, Player.Status.IN_GAME);
        statrtNewGame(player, new PlayerAI());
    }
    
    //מתחילה משחק חדש נגד שחקן אחר
    private void startNewGameNet(PlayerNet p1, PlayerNet p2)
    {
        log("Client: " + p1.getAppSocket().getRemoteAddress() + " START to Play with " + p2.getAppSocket().getRemoteAddress() + "\n");
        setStatusOfPlayer(searchPlayerInList(p1.getID()), Player.Status.IN_GAME);
        setStatusOfPlayer(searchPlayerInList(p2.getID()), Player.Status.IN_GAME);
        statrtNewGame(p1, p2);
    }
    
    //מתחילה משחק חדש
    private synchronized void statrtNewGame(Player p1, Player p2)
    {
        g = new Game(p1, p2);
        games.add(g);
        g.setId("" + countGames++);
        p1.setGameID(g.getId());
        p2.setGameID(g.getId());
        g.startNewGame();
    }
    
    //מחפשת שחקן שממתין למשחק
    private PlayerNet searchPlayerToPlay(String id)
    {
        for (int i = 0; i < clientList.size(); i++) {
            if(!clientList.get(i).getID().equals(id) && clientList.get(i).getStatus() == Player.Status.WAIT_FOR_PARTNER)
                return clientList.get(i);
        }
        return null;
    }
    
    //מחפשת שחקן ברשימת השחקנים
    private int searchPlayerInList(String id)
    {
        for (int i = 0; i < clientList.size(); i++) {
            if(clientList.get(i).getID().equals(id))
                return i;
        }
        return -1;
    }
    
    //מוציאה משתמש מרשימת המשתמשים ומנתקת אותו
    private void removeClient(String id)
    {
        log("Client: " + clientList.get(searchPlayerInList(id)).getAppSocket().getRemoteAddress() + " LEFT the SERVER.\n");
        synchronized (clientList)
        {
            clientList.remove(searchPlayerInList(id));
        }
        countPlayerNet--;
    }
    
    //מעדכן את המצב של המשתמש
    private void setStatusOfPlayer(int index, Player.Status status)
    {
        clientList.get(index).setStatus(status);
    }
    
    //מדפיסה על הלוח של השרת
    private void log(String msg)
    {
        if(msg.substring(msg.indexOf(":")+1).trim().equals(""))
            return;
        output.append(msg + "\n");
    }
    
    //תחילת סרבר
    public static void main(String[] args)
    {
        Server server = new Server();
        server.createServer();
    }
}
