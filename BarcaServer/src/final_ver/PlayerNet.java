package final_ver;

import final_ver.Message.Subjets;


public class PlayerNet extends Player
{
    private AppSocket socket;
    private Move move;
    
    
    PlayerNet(AppSocket s, String id) 
    {
        this.socket = s;
        setID(id);
        move = new Move();
    }
    
    public AppSocket getAppSocket() {
        return socket;
    }
    
    //מעדכן להתחלת המשחק
    @Override
    public void startGame(State s) 
    {
        Message msg = new Message(Subjets.NEW_GAME);
        msg.setBoard(s.getBoard());
        msg.setCurrentPlayer(this.getCurrentPlayer());
        socket.writeMessage(msg);
    }

    //ממתין למהלך משחקן שהוא במצב הפחדה
    private Move heAfraid(State s)
    {
        Message msg = new Message(Subjets.SHOW_OPTION_MOVE);
        msg.setBoard(s.getBoard());
        msg.setOptionToMove(s.checkAnimal(move.getSrc()));
        socket.writeMessage(msg);
        
        while(true)
        {
            msg = socket.readMessage();
            if(msg == null)
                break;
            if(s.isSpace(msg.getBoardPressed()))
            {
                move.setDest(msg.getBoardPressed());
                return move;
            }
            if(socket.isClosed())
                break;
        }
        return null;
    }
    
    //ממתין למהלך של המשתמש
    @Override
    public Move tellTomakeMove(State s)
    {
        Message msg = new Message(Subjets.MAKE_MOVE);
        socket.writeMessage(msg);
        if(s.getHeAfraid() != null)
        {
            move.setSrc(s.getHeAfraid());
            return heAfraid(s);
        }
        
        Message temp;
        while(true)
        {
            msg = socket.readMessage();
            if(msg == null)
                break;
            if(msg.getSubject() == Subjets.BOARD_PRESSED)
            {
                if(!s.isSpace(msg.getBoardPressed()))
                {
                    temp = new Message(Subjets.SHOW_OPTION_MOVE);
                    temp.setBoard(s.getBoard());
                    temp.setOptionToMove(s.checkAnimal(msg.getBoardPressed()));
                    socket.writeMessage(temp);
                    move.setSrc(msg.getBoardPressed());
                }
                else
                {
                    if(move.getSrc() != null)
                    {
                        move.setDest(msg.getBoardPressed());
                        return move;
                    }
                }
            }
        }
        return null;
    }
    
    //מעדכן את המהלך החדש שנעשה
    @Override
    public void updateBoard(State s)
    {
        Message msg = new Message(Message.Subjets.UPDATE_VIEW);
        msg.setBoard(s.getBoard());
        socket.writeMessage(msg);
    }
    
    //מעדכן את השחקן שימתין לתורו
    @Override
    public void waitToYourTurn()
    {
        socket.writeMessage(Subjets.WAIT_TO_YOUR_TURN);
    }
    
    //מעדכן את הקלינט על סיום משחק
    @Override
    public void gameOver(String winner) 
    {
        Message msg = new Message(Subjets.PRINT_THE_WINNER);
        msg.setCurrentPlayer(winner);
        socket.writeMessage(msg);
    }

    //ממתין שתיגמר הספירה למשחק חדש
    @Override
    public void waitCountDown() 
    {
        socket.readMessage();
    }

    //מעדכן את הקלינט על ניצחון טכני
    @Override
    public void technicalWin()
    {
        Message msg = new Message(Subjets.TECHNICAL_WIN);
        socket.writeMessage(msg);
    }
}
