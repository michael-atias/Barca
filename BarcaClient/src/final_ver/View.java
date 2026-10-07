package final_ver;

import final_ver.Message.Subjets;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import static java.lang.Thread.sleep;
import java.util.ArrayList;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

/**
 * Type-Class that define View objects for...
 * 
 * @author מיכאל | 24/01/2022
 */
public class View
{
    //קבועים
    public static final String WIN_TITLE = "Barca Board Game";
    public static final int BOARDSIZE = 10;
    public static final String WHITE = "WHITE", BLACK = "BLACK";
    public static final int ICON_SIZE = (int)(80*0.80);
    
    //תכונות
    private Client client;
    private JFrame win;
    private JButton buttonOfBoarad[][];
    private JLabel labDown;
    private ImageIcon icon_White_Elaphent, icon_White_Lion, icon_White_Mouse;
    private ImageIcon icon_Black_Elaphent, icon_Black_Lion, icon_Black_Mouse;
    private ImageIcon icon_Water_Hales;
    
    // פעולות
    public View(Client client)
    {
        this.client = client;
        labDown = new JLabel();
        
        // load assets...
        icon_White_Elaphent = loadImage("/assets/whiteelaphent.png");
        icon_White_Lion = loadImage("/assets/whitelion.png");
        icon_White_Mouse = loadImage("/assets/whitemouse.png");
        icon_Black_Elaphent = loadImage("/assets/blackelaphent.png");
        icon_Black_Lion = loadImage("/assets/blacklion.png");
        icon_Black_Mouse = loadImage("/assets/blackmouse.png");
        icon_Water_Hales = loadImage("/assets/waterholes.png");
    }
    
    //שואלת מול איזה שחקן אתה רוצה לשחק
    public void choosePlayerToPlay()
    {
        Object[] options1 = {"Player AI", "Player NET"};
        int choose =  JOptionPane.showOptionDialog(null,
                "Please choose player to play with.",
                "AI or NET",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.PLAIN_MESSAGE,
                null,
                options1,
                null);
        Message msg = new Message(Subjets.CHOOSE_TYPE_PLAYER_TO_PLAY);
        msg.setTypeOfPlayer(choose);
        client.handleView(msg);
        if(choose == JOptionPane.CLOSED_OPTION)
            client.closeAll();
    }
    
    //מקפיצה חלון המתנה לשחקן רשת
    public void waitForPartner()
    {
        char board[][] = new char[BOARDSIZE][BOARDSIZE];
        for (int i = 0; i < BOARDSIZE; i++) {
            for (int j = 0; j < BOARDSIZE; j++) {
                board[i][j] = ' ';
            }
        }
        createGui();
        setup(board);
        setDownLabel("Wait for partner...");
    }
    
    //פותח את החלק הויזואלי
    public void statrtNewGame(char[][]board)
    {
        if(win != null)
            win.dispose();
        createGui();
        setup(board);
    }
    
    //יוצר את ממשק הגרפי ההתחלתי
    private void createGui()
    {
        win = new JFrame();
        win.setTitle(WIN_TITLE + "(" + client.getPlayerColor() + ")");
        win.setSize(700,700);
        win.setLocationRelativeTo(null);  //ממקם את המקום של החלון במרכז המסך
        win.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  // כפתור סגירה של החלון
        win.addWindowListener(new WindowAdapter() 
        {
            @Override
            public void windowClosing(WindowEvent e) 
            {
                client.handleView(new Message(Subjets.CLOSE));
                client.closeListenToClient();
            }
        });
        
        JPanel pnlCenter = new JPanel();
        pnlCenter.setLayout(new GridLayout(BOARDSIZE, BOARDSIZE));
        
        buttonOfBoarad = new JButton[BOARDSIZE][BOARDSIZE];
        
        for (int row= 0; row < BOARDSIZE; row++)        
        {
            for (int col= 0; col < BOARDSIZE; col++)            
            {
                buttonOfBoarad[row][col] = new JButton();
                buttonOfBoarad[row][col].setText(" ");
                buttonOfBoarad[row][col].setEnabled(true);
                buttonOfBoarad[row][col].setActionCommand(row + "," + col); // שומר את המיקום במטריצה של כל כפתור
                buttonOfBoarad[row][col].addActionListener(new ActionListener()
                {
                    @Override
                    public void actionPerformed(ActionEvent e)
                    {
                        JButton btn = (JButton) e.getSource();//מקבל את הכפתור שנלחץ
                        String indexs = btn.getActionCommand(); //מקבל את השם ששמרנו באקשין קומנד לתוך סטרינג
                        int row = Integer.parseInt(indexs.substring(0, indexs.indexOf(','))); // ממיר מסטרינג למספר שלם את מה שקיבלנו מהאקשין קומנד
                        int col = Integer.parseInt(indexs.substring(indexs.indexOf(',')+1));
                        Message msg = new Message(Subjets.BOARD_PRESSED);
                        msg.setBoardPressed(new Location(row, col));
                        client.handleView(msg);
                    }
                });
                pnlCenter.add(buttonOfBoarad[row][col]);
            }
        }
        win.add(labDown, BorderLayout.SOUTH);
        win.add(pnlCenter, BorderLayout.CENTER);
    }
    
    
    //מקים ממשק גרפי לפי לוח לוגי שקיבל
    private void setup(char[][] board)
    {
        setAllBtnStatus(false);
        for (int row= 0; row < BOARDSIZE; row++)        
        {
            for (int col= 0; col < BOARDSIZE; col++)
            {
                switch(board[row][col])
                {
                    case(' '):buttonOfBoarad[row][col].setIcon(null);
                              break;
                    case('E'):buttonOfBoarad[row][col].setText("");
                              buttonOfBoarad[row][col].setIcon(icon_White_Elaphent);
                              buttonOfBoarad[row][col].setDisabledIcon(icon_White_Elaphent);
                              buttonOfBoarad[row][col].setEnabled(true);
                              break;
                    case('e'):buttonOfBoarad[row][col].setText("");
                              buttonOfBoarad[row][col].setIcon(icon_Black_Elaphent);
                              buttonOfBoarad[row][col].setDisabledIcon(icon_Black_Elaphent);
                              break;
                    case('M'):buttonOfBoarad[row][col].setText("");
                              buttonOfBoarad[row][col].setIcon(icon_White_Mouse);
                              buttonOfBoarad[row][col].setDisabledIcon(icon_White_Mouse);
                              buttonOfBoarad[row][col].setEnabled(true);
                              break;
                    case('m'):buttonOfBoarad[row][col].setText("");
                              buttonOfBoarad[row][col].setIcon(icon_Black_Mouse);
                              buttonOfBoarad[row][col].setDisabledIcon(icon_Black_Mouse);
                              break;
                    case('L'):buttonOfBoarad[row][col].setText("");
                              buttonOfBoarad[row][col].setIcon(icon_White_Lion);
                              buttonOfBoarad[row][col].setDisabledIcon(icon_White_Lion);
                              buttonOfBoarad[row][col].setEnabled(true);
                              break;
                    case('l'):buttonOfBoarad[row][col].setText("");
                              buttonOfBoarad[row][col].setIcon(icon_Black_Lion);
                              buttonOfBoarad[row][col].setDisabledIcon(icon_Black_Lion);
                              break;
                }
                if(row%2== 0 && col%2 == 0 || row%2!= 0 && col%2 != 0)
                    buttonOfBoarad[row][col].setBackground(Color.WHITE);
                else
                    buttonOfBoarad[row][col].setBackground(Color.cyan);
            }
        }
        
        update(3, 3, icon_Water_Hales, Color.GRAY);
        update(3, 6, icon_Water_Hales, Color.GRAY);
        update(6, 3, icon_Water_Hales, Color.GRAY);
        update(6, 6, icon_Water_Hales, Color.GRAY);
        
        win.setVisible(true);
    }
    
    //מעדכן כל דבר שקורה על הלוח הגרפי
    public void updateBoard(char [][]board)
    {
        setAllBtnStatus(false);
        for (int row= 0; row < BOARDSIZE; row++)        
        {
            for (int col= 0; col < BOARDSIZE; col++)            
            {
                switch(board[row][col])
                {
                    case(' '):buttonOfBoarad[row][col].setIcon(null);
                              break;
                    case('E'):update(row, col, icon_White_Elaphent, null);
                              if(client.getPlayerColor().equals(WHITE))
                                  buttonOfBoarad[row][col].setEnabled(true);
                              break;
                    case('e'):update(row, col, icon_Black_Elaphent, null);
                              if(client.getPlayerColor().equals(BLACK))
                                  buttonOfBoarad[row][col].setEnabled(true);
                              break;
                    case('M'):update(row, col, icon_White_Mouse, null);
                              if(client.getPlayerColor().equals(WHITE))
                                  buttonOfBoarad[row][col].setEnabled(true);
                              break;
                    case('m'):update(row, col, icon_Black_Mouse, null);
                              if(client.getPlayerColor().equals(BLACK))
                                  buttonOfBoarad[row][col].setEnabled(true);
                              break;
                    case('L'):update(row, col, icon_White_Lion, null);
                              if(client.getPlayerColor().equals(WHITE))
                                  buttonOfBoarad[row][col].setEnabled(true);
                              break;
                    case('l'):update(row, col, icon_Black_Lion, null);
                              if(client.getPlayerColor().equals(BLACK))
                                  buttonOfBoarad[row][col].setEnabled(true);
                              break;
                }
                if(row%2== 0 && col%2 == 0 || row%2!= 0 && col%2 != 0)
                    buttonOfBoarad[row][col].setBackground(Color.WHITE);
                else
                    buttonOfBoarad[row][col].setBackground(Color.cyan);
            }
        }
        
        if(buttonOfBoarad[3][3].getIcon() == null)
            update(3, 3, icon_Water_Hales, Color.GRAY);
        
        if(buttonOfBoarad[3][6].getIcon() == null)
            update(3, 6, icon_Water_Hales, Color.GRAY);

        if(buttonOfBoarad[6][3].getIcon() == null)
            update(6, 3, icon_Water_Hales, Color.GRAY);
        
        if(buttonOfBoarad[6][6].getIcon() == null)
            update(6, 6, icon_Water_Hales, Color.GRAY);
    }
    
    //מעדכן את היופי של הכפתורים
    private void update(int row, int col, ImageIcon img, Color color)
    {
        buttonOfBoarad[row][col].setText("");
        buttonOfBoarad[row][col].setBackground(color);
        buttonOfBoarad[row][col].setIcon(img);
        buttonOfBoarad[row][col].setDisabledIcon(img);
    }
    
    //חלון שמראה תוצאת נצחון
    public void winWindow(String winner)
    {
        String winLabel = "Game Over: " + winner + " is the Winner! ";
        setAllBtnStatus(false);
        int count = 5;
        while(count > 0)
        {
            setDownLabel(winLabel + "New game in: " + count-- + "...");
            mySleep(800);
        }
        Message msg = new Message(Subjets.THE_COUNTDOWN_IS_OVER);
        client.handleView(msg);
    }
    
    //חלון שמראה נצחון טכני
    public void technicalWinWindow()
    {
        String winLabel = "Game Over: you won! ";
        setDownLabel(winLabel);
        setAllBtnStatus(false);
        String msg = "Your opponent left the game.";
        showJOption(msg);
        int count = 4;
        while(count > 0)
        {
            setDownLabel(winLabel + "Close game in: " + count-- + "...");
            mySleep(700);
        }
    }
    
    //מקפיצה חלון להודעה למשתמש
    public void showJOption(String msg)
    {
        JFrame win = new JFrame();
        JOptionPane.showMessageDialog(win, msg);
        win.dispose();
    }
    
    //מדליק או מכבה את כל הכפתורים
    public void setAllBtnStatus(boolean status)
    {
        for (int row= 0; row < BOARDSIZE; row++)        
            for (int col= 0; col < BOARDSIZE; col++)            
                buttonOfBoarad[row][col].setEnabled(status);
    }
    
    //מצייר ומדליק את  כל הכפתורים שאפשר לנוע בהם עם הכלי שנבחר
    public void showOptionToMove(ArrayList<Location> move)
    {
        int i,size = move.size();
        for (i = 0; i < size; i++)        
        {
            buttonOfBoarad[move.get(i).getRow()][move.get(i).getCol()].setEnabled(true);
            buttonOfBoarad[move.get(i).getRow()][move.get(i).getCol()].setBackground(Color.GREEN);
        }
    }
    
    //מעדכן את התווית שאומרת של מי התור לשחק עכשיו
    public void setDownLabel(String str)
    {
        labDown.setText(str);
    }
    
    //טוען אייקונים
    private ImageIcon loadImage(String fileName)
    {
        // טעינת התמונה מתוך הקובץ שנימצא בתקיית הנכסים
        ImageIcon imgIcon = new ImageIcon(getClass().getResource(fileName)); 
        
        imgIcon = new ImageIcon(imgIcon.getImage().getScaledInstance(ICON_SIZE, ICON_SIZE, Image.SCALE_SMOOTH));
        return imgIcon;
    }
    
    //סוגר תחלון
    public void closeWin()
    {
        if(win != null)
            win.dispose();
    }
    
    //עוצר את התוכנית לכמות השניות שקיבל
    private void mySleep(long time)
    {
        try {
            sleep(time);
        } catch (InterruptedException ex) 
        {
            System.out.println("Client.View.mySleep.");
        }
    }
}