package final_ver;

import java.io.IOException;
import java.net.*;
import javax.swing.JFrame;
import javax.swing.JOptionPane;


public class Client
{   
    private AppSocket appSocket;
    private View view;
    private String playerColor;
    private boolean toClose;
    
    //כל הפעולות עד שהקליינט מחובר לשרת
    public void startClient()
    {
        toClose = true;
        if(connectToServer())
            return;
        view = new View(this);
        loopWithServer();
    }
    
    //מתחבר לשרת
    private boolean connectToServer()
    {
        try {       
            String IPAndPort = JOptionPane.showInputDialog("Enter SERVER Address [IP:PORT]", InetAddress.getLocalHost().getHostAddress() + ":2000");
            String Port = IPAndPort.substring(IPAndPort.indexOf(":")+1);
            int serverPort = Integer.parseInt(Port);
            String serverIP = IPAndPort.substring(0, IPAndPort.indexOf(":"));
            Socket s1=new Socket(serverIP, serverPort);
            Socket s2=new Socket(serverIP, serverPort);
            appSocket = new AppSocket(s1,s2);
        } catch (Exception ex)
        {
            JFrame win = new JFrame();
            String msg = "The IP or Port was not found Please try again later.";
            JOptionPane.showMessageDialog(win, msg);
            win.dispose();
            return true;
        }
        return false;
    }
    
    //מאזין להודעות מהשרת
    private void loopWithServer()
    {
        Thread read = new Thread(new Runnable() 
        {
            @Override
            public void run() 
            {
                while(toClose)
                {
                    Message msg = appSocket.readMessage();
                    if(msg == null)
                    {
                        closeAll();
                        break;
                    }
                    switch(msg.getSubject())
                    {
                        case CHOOSE_TYPE_PLAYER_TO_PLAY:
                            view.choosePlayerToPlay();
                            break;
                        case WAIT_TO_OTHER_PLAYER:
                            playerColor = "wait";
                            view.waitForPartner();
                            break;
                        case NEW_GAME:
                            if(msg.getCurrentPlayer().equals(View.BLACK))
                            {
                                playerColor = View.BLACK;
                                view.statrtNewGame(msg.getBoard());
                                view.setAllBtnStatus(false);
                            }
                            else
                            {
                                playerColor = View.WHITE;
                                view.statrtNewGame(msg.getBoard());
                            }
                            break;
                        case WAIT_TO_YOUR_TURN:
                            view.setDownLabel("Wait Turn.");
                            view.setAllBtnStatus(false);
                            break;
                        case MAKE_MOVE:
                            view.setDownLabel("Play Turn.");
                            break;
                        case SHOW_OPTION_MOVE:
                            view.updateBoard(msg.getBoard());
                            view.showOptionToMove(msg.getOptionToMove());
                            break;
                        case UPDATE_VIEW:
                            view.updateBoard(msg.getBoard());
                            break;
                        case PRINT_THE_WINNER:
                            view.winWindow(msg.getCurrentPlayer());
                            break;
                        case TECHNICAL_WIN:
                            view.technicalWinWindow();
                        case CLOSE:
                            closeAll();
                    }
                } 
                view.showJOption("lost connection with server we closing now.");
            }
        });
        read.start();
    }
    
    //שולח הודעות לשרת
    public void handleView(Message msg)
    {
        Thread writeToServer = new Thread(new Runnable() 
        {
            @Override
            public void run() 
            {
                if(msg.getSubject() == Message.Subjets.CLOSE)
                    appSocket.writeMessageCmd(msg);
                else
                    appSocket.writeMessage(msg);
            }
        });
        writeToServer.start();
    }
    
    //סוגר את המשתמש
    public void closeAll()
    {
        appSocket.close();
        view.closeWin();
    }

    //מחזירה את הצבע של השחקן במשחק
    public String getPlayerColor() 
    {
        return playerColor;
    }
    
    //סוגר את הלולאה שמאזינה לשרת
    public void closeListenToClient()
    {
        this.toClose = false;
    }
    
    //פונקציית ההרצה
    public static void main(String[] args) {
        Client client = new Client();
        client.startClient();
    }
}
