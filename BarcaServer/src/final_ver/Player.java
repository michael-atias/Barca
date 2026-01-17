package final_ver;


public abstract class Player 
{
    public enum Status 
    {
        IN_GAME,
        WAIT_FOR_PARTNER,
        NOT_DECLARED
    }
     
    private String currentPlayer;
    private Status inGame;
    private String ID;
    private String gameID;
    
    //מודיעה על משחק חדש
    public abstract void startGame(State s);
    //מודיע על עשיית מהלך
    public abstract Move tellTomakeMove(State s);
    //מעדכנת את לוח המשחק
    public abstract void updateBoard(State s);
    //שולחת הודעת המתנה
    public abstract void waitToYourTurn();
    //מודיעה שהמשחק נגמר
    public abstract void gameOver(String winner);
    //מודיעה שנגמרה הספירה לאחור
    public abstract void waitCountDown();
    //ניצחון טכני
    public abstract void technicalWin();

    public String getCurrentPlayer() {
        return currentPlayer;
    }

    public void setCurrentPlayer(String currentPlayer) {
        this.currentPlayer = currentPlayer;
    }
    
    public Status getStatus() {
        return inGame;
    }

    public void setStatus(Status inGame) {
        this.inGame = inGame;
    }
    
    public String getID()
    {
        return this.ID;
    }
    
    public void setID(String id)
    {
        this.ID = id;
    }

    public String getGameID() {
        return gameID;
    }

    public void setGameID(String MyGameID) {
        this.gameID = MyGameID;
    }
    
}
