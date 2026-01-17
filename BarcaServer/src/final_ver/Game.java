package final_ver;

import static final_ver.State.BLACK;
import static final_ver.State.WHITE;
import java.util.ArrayList;


public class Game
{
    private Player player1;
    private Player player2;
    private Player currentPlayer;
    private State state;
    private String id;
    private boolean toClose;

    public Game(Player player1, Player player2) 
    {
        this.player1 = player1;
        this.player2 = player2;
        this.state = new State();
        toClose = true;
    }    
    
    //מנהלת את המשחק
    public void startNewGame() 
    {
        Thread game = new Thread(new Runnable() 
        {
            @Override
            public void run() 
            {
                while(toClose)
                {
                    init();
                    while(toClose)
                    {
                        waitTurn(getOpponent(currentPlayer));
                        playTurn(currentPlayer);
                        if(isWin())
                            break;
                        switchTurn();
                    }
                    if(toClose)
                        gameOver();
                }
            }
        });
        game.start();
    }
    
    //מאתחלת משחק חדש
    private void init()
    {
        state.setup();
        player1.setCurrentPlayer(WHITE);
        player2.setCurrentPlayer(BLACK);

        player1.startGame(state);
        player2.startGame(state);
        
        currentPlayer = player1;
    }
    
    //שולחת הודעת המתנה
    private void waitTurn(Player p)
    {
        p.waitToYourTurn();
    }
   
    //מחזירה את השחקן היריב
    private Player getOpponent(Player p)
    {
        if(p == player1)
            return player2;
        return player1;
    }
    
    //מנהלת כל תור במשחק
    private void playTurn(Player p)
    {
        if(state.getHeAfraid() != null)
            ifAnimalAfraided();
        Location afraid = state.makeMove(currentPlayer.tellTomakeMove(state));
        state.setHeAfraid(afraid);
        player1.updateBoard(state);
        player2.updateBoard(state);
    }
    
    //בודק אם יש לכלי לאן לזוז שהוא מפוחד
    private void ifAnimalAfraided()
    {
        ArrayList<Location> tmp = state.checkAnimal(state.getHeAfraid());
        
        if(tmp != null && tmp.isEmpty())
            state.setHeAfraid(null);
    }
    
    //בודקת נצחון
    private boolean isWin()
    {
        return state.checkWin();
    }
    
    //מחליפה תור
    private void switchTurn()
    {
        state.switchTurn();
        currentPlayer = getOpponent(currentPlayer);
    }
    
    //מודיעה על סוף משחק
    private void gameOver()
    {
        player1.gameOver(state.getCurrentP());
        player2.gameOver(state.getCurrentP());
        
        player1.waitCountDown();
        player2.waitCountDown();
    }
    
    public String getIDPlayer1()
    {
        return player1.getID();
    }
    
    public String getIDPlayer2()
    {
        return player2.getID();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
    
    public void closeGame()
    {
        toClose = false;
    }
}
