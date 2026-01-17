package final_ver;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;


public class Message implements Serializable
{
    public enum Subjets 
    {
        CHOOSE_TYPE_PLAYER_TO_PLAY,
        WAIT_TO_OTHER_PLAYER,
        NEW_GAME,
        MAKE_MOVE,
        SHOW_OPTION_MOVE,
        BOARD_PRESSED,
        UPDATE_VIEW,
        PRINT_THE_WINNER,
        WAIT_TO_YOUR_TURN,
        THE_COUNTDOWN_IS_OVER,
        TECHNICAL_WIN,
        CLOSE,
    }
        
    // Attributes תכונות
    private Subjets subject;
    private char[][] board;
    private Location boardPressed;
    private ArrayList<Location> optionToMove;
    private String currentPlayer;
    private int typeOfPlayer;
    
    // Methoods פעולות
    public Message(Subjets subj)
    {
        this.subject = subj;
    }
    
    public Subjets getSubject()
    {
        return subject;
    }
    
    public void setSubject(Subjets subject)
    {
        this.subject = subject;
    }
    
    public Location getBoardPressed() 
    {
        return boardPressed;
    }

    public void setBoardPressed(Location boardPressed)
    {
        this.boardPressed = new Location(boardPressed);
    }

    public char[][] getBoard() {
        return board;
    }

    public void setBoard(char[][] board) 
    {
        this.board = new char[board.length][board[0].length];
         for (int i = 0; i < 10; i++)
             for (int j = 0; j < 10; j++)
                 this.board[i][j] = board[i][j];
    }

     public ArrayList<Location> getOptionToMove() {
        return optionToMove;
    }

     //כל המהלכים שאפשר לעשות במהלך הנוכחי
    public void setOptionToMove(ArrayList<Location> optionToMove) {
        this.optionToMove=new ArrayList();
        for (int i = 0; i < optionToMove.size(); i++) 
            this.optionToMove.add(new Location(optionToMove.get(i)));
    }

    public String getCurrentPlayer() {
        return currentPlayer;
    }

    public void setCurrentPlayer(String currentPlayer) {
        this.currentPlayer = currentPlayer;
    }

    public int getTypeOfPlayer() {
        return typeOfPlayer;
    }

    public void setTypeOfPlayer(int typeOfPlayer) {
        this.typeOfPlayer = typeOfPlayer;
    }

    @Override
    public String toString() {
        return "Message{" + "subject=" + subject + ", board=" + board + ", boardPressed=" + boardPressed + ", optionToMove=" + optionToMove + ", currentPlayer=" + currentPlayer + ", typeOfPlayer=" + typeOfPlayer + '}';
    }
    
}