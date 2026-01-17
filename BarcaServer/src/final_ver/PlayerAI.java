package final_ver;

import java.util.ArrayList;


public class PlayerAI extends Player
{
    private static final int EVAL_WIN_SCORE = 100;  // eval win score (minimax)
    private static final int EVAL_LOSS_SCORE = 0;// eval loss score (minimax)
    private static final long MAX_TIME_FOR_MINMAX = 7 *1000;
    private static final int[][] ELEPHENT_EVAL_SCORE_MAP = {
                                                            {2,0,0,3,0,0,3,0,0,2},
                                                            {0,3,0,4,4,4,5,0,3,0},
                                                            {0,0,5,6,5,5,6,5,0,0},
                                                            {3,4,5,15,5,5,15,5,4,3},
                                                            {0,3,5,6,6,6,6,5,3,0},
                                                            {0,3,5,6,6,6,6,5,3,0},
                                                            {3,4,5,15,5,5,15,5,4,3},
                                                            {0,0,5,6,5,5,6,5,0,0},
                                                            {0,3,0,4,4,4,5,0,3,0},
                                                            {2,0,0,3,0,0,3,0,0,2},
                                                           };
    private static final int[][] LION_EVAL_SCORE_MAP = {
                                                        {3,0,0,2,0,0,2,0,0,3},
                                                        {0,4,0,0,3,3,0,0,4,0},
                                                        {0,0,5,0,4,4,0,5,0,0},
                                                        {3,0,0,15,0,0,15,0,0,3},
                                                        {0,4,5,0,6,6,0,5,4,0},
                                                        {0,4,5,0,6,6,0,5,4,0},
                                                        {3,0,0,15,0,0,15,0,0,3},
                                                        {0,0,5,0,4,4,0,5,0,0},
                                                        {0,4,0,0,3,3,0,0,4,0},
                                                        {3,0,0,2,0,0,2,0,0,3},
                                                        };
    private static final int[][] MOUSE_EVAL_SCORE_MAP = {
                                                        {0,0,0,3,0,0,3,0,0,0},
                                                        {0,0,0,4,0,0,4,0,0,0},
                                                        {0,0,0,6,0,0,5,0,0,0},
                                                        {4,5,6,15,6,6,15,6,5,4},
                                                        {0,0,0,7,0,0,7,0,0,0},
                                                        {0,0,0,7,0,0,7,0,0,0},
                                                        {4,5,6,15,6,6,15,6,5,4},
                                                        {0,0,0,6,0,0,5,0,0,0},
                                                        {0,0,0,4,0,0,4,0,0,0},
                                                        {0,0,0,3,0,0,3,0,0,0},
                                                        };
    private String maxPlayerInMinMax;

    public PlayerAI() {
        setID(null);
    }

    @Override
    public void startGame(State s) {}
    
    @Override
    public void waitToYourTurn() {}
    
    @Override
    public Move tellTomakeMove(State s)
    {
        return getMinimaxMove(s);
    }
    
    @Override
    public void updateBoard(State s) {}
    
    @Override
    public void gameOver(String winner) {}
    
    @Override
    public void waitCountDown() {}
    
    @Override
    public void technicalWin(){}
    
    //---------------MINIMAX-----------------//
    
    //מחזירה את המהלך הכי טוב לשחקן שקרא לה
    public Move getMinimaxMove(State state)
    {
        State s;
        long maxTimeForMinMax = MAX_TIME_FOR_MINMAX;
        maxPlayerInMinMax = this.getCurrentPlayer();
        
        int maxDepth = 1;
        long t1,t2, total=0;
        MoveMinMax minimaxMove = null;
        
        while((total*4) < maxTimeForMinMax)
        {
            s = new State(state);
            t1 = System.currentTimeMillis();
            minimaxMove = minMax(s, true, 0, maxDepth);
            t2 = System.currentTimeMillis();
            total = t2 - t1;
            maxTimeForMinMax -= total;
            maxDepth++;
        }
        
        Move minMax = new Move();
        minMax.setSrc(minimaxMove.getSrc());
        minMax.setDest(minimaxMove.getDest());
        return minMax;
    }
    
    //מחפשת את המהלך הכי טוב
    private MoveMinMax minMax(State s, boolean isMax, int depth, int maxDepth)
    {
        MoveMinMax bestMove = new MoveMinMax();
        if(isTerminal(s))
            return new MoveMinMax(eval(s),depth);
        
        if(depth == maxDepth)
            return new MoveMinMax(eval(s),depth);
        
        ArrayList<MoveMinMax> allPosibleMove = null;
        if(s.getHeAfraid() != null)
        {
            ArrayList<Location> temp = s.checkAnimal(s.getHeAfraid());
            if(temp == null) //אם אין לו לאן ללכת
                allPosibleMove = getAllPossibleMoves(s);
            else
                allPosibleMove = castLocationToMinMaxMove(s.getHeAfraid(), temp);
        }
        else
            allPosibleMove = getAllPossibleMoves(s);
        if(isMax)
        {
            bestMove.setScore(Integer.MIN_VALUE);
            
            for (int i = 0; i < allPosibleMove.size(); i++)
            {
                applyMove(allPosibleMove.get(i), s);
                MoveMinMax tempMove = minMax(s, false, depth+1, maxDepth);
                undoMove(allPosibleMove.get(i), s);

                if(depth == 0)
                {
                    if(tempMove.getScore() > bestMove.getScore())
                    {
                        allPosibleMove.get(i).setScore(tempMove.getScore());
                        allPosibleMove.get(i).setDepth(tempMove.getDepth());
                        bestMove = new MoveMinMax(allPosibleMove.get(i));
                    }
                }
                
                if(tempMove.getScore() > bestMove.getScore())
                    bestMove = new MoveMinMax(tempMove.getScore(),tempMove.getDepth());
                
                if(tempMove.getScore() == bestMove.getScore())
                {
                    if(tempMove.getDepth() < bestMove.getDepth())
                        bestMove = new MoveMinMax(tempMove.getScore(),tempMove.getDepth());
                }  
            }
        }
        else
        {
            bestMove.setScore(Integer.MAX_VALUE);
            
            for (int i = 0; i < allPosibleMove.size(); i++)
            {
                applyMove(allPosibleMove.get(i), s);
                MoveMinMax tempMove = minMax(s, true, depth+1, maxDepth);
                undoMove(allPosibleMove.get(i), s);
                if(tempMove.getScore() < bestMove.getScore())
                    bestMove = new MoveMinMax(tempMove.getScore(),tempMove.getDepth());
                
                if(tempMove.getScore() == bestMove.getScore())
                    if(tempMove.getDepth() > bestMove.getDepth())
                        bestMove = new MoveMinMax(tempMove.getScore(),tempMove.getDepth());
            }
        }
       return bestMove;
    }
    
    //בודק אם הגענו לעלה בעץ
    private boolean isTerminal(State s)
    {
        return s.checkWin();
    }
    
   //נותנת ניקוד למצב של לוח
    private double eval(State s)
    {
        double evalValue = 0;
        evalValue =  inRangeOfHole(s);
        return evalValue;
    }
    
    //בודק אם כל הכלים במשחק בתווך של הבאר
    private double inRangeOfHole(State s)
    {
        double sumWhite = 0, sumBlack = 0, result;
        
        sumWhite = getScoreForWhite(s);
        sumBlack = getScoreForBlack(s);
        
        result = sumWhite + sumBlack + 1;
        
        if(maxPlayerInMinMax.equals(s.WHITE))
            return (sumWhite/result)*100.0;
        else
            return (sumBlack/result)*100.0;
    }
    
    //מחזירה ניקוד על המקומות של הכלים הלבנים
    private int getScoreForWhite(State s)
    {
        int sum = 0;
        for (int i = 0; i < s.getCurrentPlacesForWhite().length; i++) 
        {
            switch(s.getBoard()[s.getCurrentPlacesForWhite()[i].getRow()][s.getCurrentPlacesForWhite()[i].getCol()])
            {
                case('E'): sum += ELEPHENT_EVAL_SCORE_MAP[s.getCurrentPlacesForWhite()[i].getRow()][s.getCurrentPlacesForWhite()[i].getCol()];
                           break;
                case('L'):sum += LION_EVAL_SCORE_MAP[s.getCurrentPlacesForWhite()[i].getRow()][s.getCurrentPlacesForWhite()[i].getCol()];
                          break;
                case('M'):sum += MOUSE_EVAL_SCORE_MAP[s.getCurrentPlacesForWhite()[i].getRow()][s.getCurrentPlacesForWhite()[i].getCol()];
            }
        }
        return sum;
    }
    
    //מחזירה ניקוד על המקומות של הכלים השחורים
    private int getScoreForBlack(State s)
    {
        int sum = 0;
        for (int i = 0; i < s.getCurrentPlacesForBlack().length; i++) 
        {
            switch(s.getBoard()[s.getCurrentPlacesForBlack()[i].getRow()][s.getCurrentPlacesForBlack()[i].getCol()])
            {
                case('e'): sum += ELEPHENT_EVAL_SCORE_MAP[s.getCurrentPlacesForBlack()[i].getRow()][s.getCurrentPlacesForBlack()[i].getCol()];
                           break;
                case('l'):sum += LION_EVAL_SCORE_MAP[s.getCurrentPlacesForBlack()[i].getRow()][s.getCurrentPlacesForBlack()[i].getCol()];
                          break;
                case('m'):sum += MOUSE_EVAL_SCORE_MAP[s.getCurrentPlacesForBlack()[i].getRow()][s.getCurrentPlacesForBlack()[i].getCol()];
            }
        }
        return sum;
    }
    
    //מחליף תור במינימקס
    private String getOponent(String p)
    {
        if(p.equals("BLACK"))
            return "WHITE";
        else
            return "BLACK";
    }
    
    //עושה מהלך ברקורסיה
    private void applyMove(MoveMinMax move, State s)
    {
        s.makeMove(move);
        s.setCurrentP(getOponent(s.getCurrentP()));
    }
    
    //עושה את המהלך הקודם
    private void undoMove(MoveMinMax m, State s)
    {
        s.setCurrentP(getOponent(s.getCurrentP()));
        s.getBoard()[m.getSrc().getRow()][m.getSrc().getCol()] = s.getBoard()[m.getDest().getRow()][m.getDest().getCol()];
        s.getBoard()[m.getDest().getRow()][m.getDest().getCol()] = s.EMPTY_PLACE;
        for (int i = 0; i < s.getCurrentPlacesForWhite().length; i++) 
        {
            if(s.getCurrentP().equals("WHITE"))
            {
                if(s.getCurrentPlacesForWhite()[i].getRow() == m.getDest().getRow() && s.getCurrentPlacesForWhite()[i].getCol() == m.getDest().getCol())
                {
                    s.getCurrentPlacesForWhite()[i].setRow(m.getSrc().getRow());
                    s.getCurrentPlacesForWhite()[i].setCol(m.getSrc().getCol());
                    break;
                }
            }
            if(s.getCurrentP().equals("BLACK"))
            {
                if(s.getCurrentPlacesForBlack()[i].getRow() == m.getDest().getRow() && s.getCurrentPlacesForBlack()[i].getCol() == m.getDest().getCol())
                {
                    s.getCurrentPlacesForBlack()[i].setRow(m.getSrc().getRow());
                    s.getCurrentPlacesForBlack()[i].setCol(m.getSrc().getCol());
                    break;
                }
            }
        }
    }
    
    //ממירה רשימה של לוקיישנים לרשימה של מובים
    private ArrayList<MoveMinMax> castLocationToMinMaxMove(Location src, ArrayList<Location> temp)
    {
        ArrayList<MoveMinMax> m = new ArrayList<>();
        for (int i = 0; i < temp.size(); i++)
                m.add(new MoveMinMax(src, temp.get(i), 0, 0));
        return m;
    }
    
    //מחזירה את כל המהלכים שאפשר לעשות
    private ArrayList<MoveMinMax> givePossibleMove(Location arr[], State s)
    {
        ArrayList<MoveMinMax> allPossibleMoves = new ArrayList();
        ArrayList<Location> temp = new ArrayList();
        for (int i = 0; i < arr.length; i++)
        {
            temp = s.checkAnimal(arr[i]);
            allPossibleMoves.addAll(castLocationToMinMaxMove(arr[i], temp));
        }
        return allPossibleMoves;
    }
    
    //מחזיר את כל המהלכים ששחקן יכול לעשות
    private ArrayList<MoveMinMax> getAllPossibleMoves(State s)
    {
        if(s.getCurrentP().equals(s.BLACK))
            return givePossibleMove(s.getCurrentPlacesForBlack(), s);
        else
            return givePossibleMove(s.getCurrentPlacesForWhite(), s);
    }
}
