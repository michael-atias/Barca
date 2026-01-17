package final_ver;

import java.util.ArrayList;


public class State
{
    //קבועים
    public final static String WHITE = "WHITE",BLACK = "BLACK";
    public final static int BOARD_SIZE = 10;
    public final static char EMPTY_PLACE = ' ';
    public final static char WHITE_ELEPHANT = 'E';
    public final static char WHITE_LION = 'L';
    public final static char WHITE_MOUSE = 'M';
    public final static char BLACK_ELEPHANT = 'e';
    public final static char BLACK_LION = 'l';
    public final static char BLACK_MOUSE = 'm';
    public final static Location  []WATER_HOLES = {new Location(3,3),
                                                   new Location(3,6),
                                                   new Location(6,3),
                                                   new Location(6,6)
                                                   };
    // Attributes (מאפיינים)תכונות
    private char board[][];
    private String currentP;
    private Location heAfraid;
    private Location currentPlacesForWhite[];
    private Location currentPlacesForBlack[];

    // Methods (שיטות)פעולות
    public State()
    {
        board = new char[BOARD_SIZE][BOARD_SIZE];
        heAfraid = null;
        currentPlacesForWhite = new Location[6];
        currentPlacesForBlack = new Location[6];
    }
    
    //פעולה בונה מעתיקה לסטייט
    public State(State state)
    {
        currentPlacesForBlack = new Location[6];
        currentPlacesForWhite = new Location[6];
        
        board = new char[BOARD_SIZE][BOARD_SIZE];
        for (int i = 0; i < BOARD_SIZE; i++)
            for (int j = 0; j < BOARD_SIZE; j++)
                board[i][j] = state.getBoard()[i][j];
        
        for (int i = 0; i < state.currentPlacesForBlack.length; i++) 
        {
            currentPlacesForBlack[i] = new Location(state.currentPlacesForBlack[i]);
            currentPlacesForWhite[i] = new Location(state.currentPlacesForWhite[i]);
        }
        heAfraid = state.getHeAfraid();
        currentP = state.getCurrentP();
    }

    //מגדיר שחקן נוכחי
    public void setCurrentP(String currentP)
    {
        this.currentP = currentP;
    }

    //מחזיר לוח לוגי נוכחי
    public char[][] getBoard()
    {
        return board;
    }

    //מחזיר שחקן נוכחי
    public String getCurrentP()
    {
        return currentP;
    }
    
    //מחזיר את היריב
    public String getOponentPlayer(String player)
    {
        if(player.equals(BLACK))
            return WHITE;
        return BLACK;
    }

    public Location[] getCurrentPlacesForWhite() 
    {
        return currentPlacesForWhite;
    }

    public Location[] getCurrentPlacesForBlack() 
    {
        return currentPlacesForBlack;
    }
    
    public Location getHeAfraid() 
    {
        return heAfraid;
    }
    
    public void setHeAfraid(Location ha) 
    {
        heAfraid = ha;
    }
    
    //אופציות לתצוגת הפתיחה של משחק
    public void setup()
    {
        for (int row = 0; row < BOARD_SIZE; row++)        
            for (int col= 0; col < BOARD_SIZE; col++)            
                board[row][col] = EMPTY_PLACE;
        setup1(); //משחק התחלתי
        //setup2(); //נצחון ללבן
        //setup3(); //נצחון לשחור
        setPlaces();
        heAfraid = null;
    }
    
    // פעולה לאיתחול משחק חדש
    private void setup1()
    {
        board[0][4] = BLACK_ELEPHANT; 
        board[0][5] = BLACK_ELEPHANT; 
        board[1][3] = BLACK_LION;
        board[1][4] = BLACK_MOUSE;
        board[1][6] = BLACK_LION; 
        board[1][5] = BLACK_MOUSE;
        
        board[8][3] = WHITE_LION;
        board[8][4] = WHITE_MOUSE;
        board[8][5] = WHITE_MOUSE;
        board[8][6] = WHITE_LION; 
        board[9][4] = WHITE_ELEPHANT;
        board[9][5] = WHITE_ELEPHANT;
        
        currentP = WHITE;
    }
    
    //מהלך אחד לפני נצחון של לבן
    private void setup2()
    {
        board[0][4] = BLACK_ELEPHANT; 
        board[0][5] = BLACK_ELEPHANT; 
        board[1][3] = BLACK_LION;
        board[1][6] = BLACK_LION; 
        board[1][4] = BLACK_MOUSE;
        board[1][5] = BLACK_MOUSE;
        
        board[3][3] = WHITE_ELEPHANT;
        board[9][5] = WHITE_ELEPHANT;
        board[3][6] = WHITE_LION;
        board[8][6] = WHITE_LION; 
        board[6][4] = WHITE_MOUSE;
        board[8][5] = WHITE_MOUSE;
        currentP = WHITE;
        //currentP = BLACK;
    }
    
    //מהלך אחד לפני נצחון של שחור
    private void setup3()
    {
        board[3][3] = BLACK_ELEPHANT; 
        board[0][5] = BLACK_ELEPHANT; 
        board[3][6] = BLACK_LION;
        board[1][6] = BLACK_LION; 
        board[6][4] = BLACK_MOUSE;
        board[1][5] = BLACK_MOUSE;
        
        board[9][4] = WHITE_ELEPHANT;
        board[9][5] = WHITE_ELEPHANT;
        board[8][3] = WHITE_LION;
        board[8][6] = WHITE_LION; 
        board[8][4] = WHITE_MOUSE;
        board[8][5] = WHITE_MOUSE;
        //currentP = BLACK;
        currentP = WHITE;
    }
    
    //מחליפה לשחקנים צדדים
    public void switchSetup()
    {
        for (int row= 0; row < BOARD_SIZE; row++)        
            for (int col= 0; col < BOARD_SIZE; col++)            
                board[row][col] = EMPTY_PLACE;
        board[0][4] = WHITE_ELEPHANT; 
        board[0][5] = WHITE_ELEPHANT; 
        board[1][3] = WHITE_LION;
        board[1][6] = WHITE_LION; 
        board[1][4] = WHITE_MOUSE;
        board[1][5] = WHITE_MOUSE;
        
        board[9][4] = BLACK_ELEPHANT;
        board[9][5] = BLACK_ELEPHANT;
        board[8][3] = BLACK_LION;
        board[8][6] = BLACK_LION; 
        board[8][4] = BLACK_MOUSE;
        board[8][5] = BLACK_MOUSE;
        
        currentP = WHITE;
    }
        
    //שמה את המיקומים של כולם במערך
    private void setPlaces()
    {
        int count = 0,count1 = 0;
        for (int i = 0; i < BOARD_SIZE; i++) 
        {
            for (int j = 0; j < BOARD_SIZE; j++) 
            {
                switch(board[i][j])
                {
                    case(EMPTY_PLACE): break;
                    case(WHITE_ELEPHANT):
                    case(WHITE_LION):
                    case(WHITE_MOUSE):currentPlacesForWhite[count++] = new Location(i,j);
                                      break;
                    case(BLACK_ELEPHANT):
                    case(BLACK_LION):
                    case(BLACK_MOUSE):currentPlacesForBlack[count1++] = new Location(i,j);
                                      break;
                }
            }
        }
    }
    
    //בודק אם נלחץ על מקום ריק
    public boolean isSpace(Location loc)
    {
        if(board[loc.getRow()][loc.getCol()] == EMPTY_PLACE)
            return true;
        return false;
    }
    
    //בודקת איזה כלי נבחר ומחזירה את האופציות שהכלי יכול לזוז
    public ArrayList<Location> checkAnimal(Location loc)
    {
        ArrayList<Location> optionToMove = new ArrayList();
        switch(board[loc.getRow()][loc.getCol()])
        {
            case(BLACK_ELEPHANT):mouseMovment(optionToMove, loc);
                      lionMovment(optionToMove, loc);
                      locOfThreatsForElephant(optionToMove);
                      return optionToMove;
            case(WHITE_ELEPHANT):mouseMovment(optionToMove, loc);
                      lionMovment(optionToMove, loc);
                      locOfThreatsForElephant(optionToMove);
                      return optionToMove;
            case(BLACK_MOUSE):mouseMovment(optionToMove, loc);
                      locOfThreatsForMouse(optionToMove);
                      return optionToMove;
            case(WHITE_MOUSE):mouseMovment(optionToMove, loc);
                      locOfThreatsForMouse(optionToMove);
                      return optionToMove;
            case(BLACK_LION):lionMovment(optionToMove, loc);
                      locOfThreatsForLion(optionToMove);
                      return optionToMove;
            case(WHITE_LION):lionMovment(optionToMove, loc);
                      locOfThreatsForLion(optionToMove);
                      return optionToMove;
            default: System.out.println("State.checkAnimal ERROR: " + loc);
                     return null;
        }
    }
    
    //מחפש במערך מיקום של חיה מסוימת
    private Location searchAnimalInArray(Location arr[], char animal)
    {
        for (int i = 0; i < arr.length; i++) 
            if(board[arr[i].getRow()][arr[i].getCol()] == animal)
                return arr[i];
        return null;
    }
    
    //מחפש במערך מיקום של חיה מסוימת מהסוף
    private Location reverseSearchAnimalInArray(Location arr[], char animal)
    {
        for (int i = arr.length-1; i > 0; i--) 
            if(board[arr[i].getRow()][arr[i].getCol()] == animal)
                return arr[i];
        return null;
    }
    
    //נותן את המיקומים שהכלי עכבר לא יכול לדרוך שם
    private void locOfThreatsForMouse(ArrayList<Location> optionToMove)
    {
        ArrayList<Location> aroundAnimal = new ArrayList();
        if(currentP.equals(BLACK))
        {
            aroundAnimal.addAll(locationAroundAnimal(searchAnimalInArray(currentPlacesForWhite, WHITE_LION)));
            aroundAnimal.addAll(locationAroundAnimal(reverseSearchAnimalInArray(currentPlacesForWhite, WHITE_LION)));
            fixPlacesToMove(optionToMove, aroundAnimal);
        }
        else
        {
            aroundAnimal.addAll(locationAroundAnimal(searchAnimalInArray(currentPlacesForBlack, BLACK_LION)));
            aroundAnimal.addAll(locationAroundAnimal(reverseSearchAnimalInArray(currentPlacesForBlack, BLACK_LION)));
            fixPlacesToMove(optionToMove, aroundAnimal);
        }
    }
    
    //נותן את המיקומים שהכלי אריה לא יכול לדרוך שם
    private void locOfThreatsForLion(ArrayList<Location> optionToMove)
    {
        ArrayList<Location> aroundAnimal = new ArrayList();
        if(currentP.equals(BLACK))
        {
            aroundAnimal.addAll(locationAroundAnimal(searchAnimalInArray(currentPlacesForWhite, WHITE_ELEPHANT)));
            aroundAnimal.addAll(locationAroundAnimal(reverseSearchAnimalInArray(currentPlacesForWhite, WHITE_ELEPHANT)));
            fixPlacesToMove(optionToMove, aroundAnimal);
        }
        else
        {
            aroundAnimal.addAll(locationAroundAnimal(searchAnimalInArray(currentPlacesForBlack, BLACK_ELEPHANT)));
            aroundAnimal.addAll(locationAroundAnimal(reverseSearchAnimalInArray(currentPlacesForBlack, BLACK_ELEPHANT)));
            fixPlacesToMove(optionToMove, aroundAnimal);
        }
    }
    
    //נותן את המיקומים שהכלי פיל לא יכול לדרוך שם
    private void locOfThreatsForElephant(ArrayList<Location> optionToMove)
    {
        ArrayList<Location> aroundAnimal = new ArrayList();
        if(currentP.equals(BLACK))
        {
            aroundAnimal.addAll(locationAroundAnimal(searchAnimalInArray(currentPlacesForWhite, WHITE_MOUSE)));
            aroundAnimal.addAll(locationAroundAnimal(reverseSearchAnimalInArray(currentPlacesForWhite, WHITE_MOUSE)));
            fixPlacesToMove(optionToMove, aroundAnimal);
        }
        else
        {
            aroundAnimal.addAll(locationAroundAnimal(searchAnimalInArray(currentPlacesForBlack, BLACK_MOUSE)));
            aroundAnimal.addAll(locationAroundAnimal(reverseSearchAnimalInArray(currentPlacesForBlack, BLACK_MOUSE)));
            fixPlacesToMove(optionToMove, aroundAnimal);
        }
    }
    
    //מסיר מהלכים לא חוקיים מהרשימה של המהלכים
    private void fixPlacesToMove(ArrayList<Location> optionToMove, ArrayList<Location> arroundAnimal)
    {
        for (int i = 0; i < optionToMove.size(); i++)
        {
            for (int j = 0; j < arroundAnimal.size(); j++)
            {
                if(optionToMove.get(i).isEqual(arroundAnimal.get(j)))
                {
                    optionToMove.remove(i);
                    i--;
                    break;
                }
            }
        }
    }
    
    //מכניס לרשימה מיקומים שהאריה יכול לזוז
    private void lionMovment(ArrayList <Location>optionToMove, Location loc)
    {
        leftMainDiagnol(optionToMove, loc);
        secondaryRightDiagnol(optionToMove, loc);
        rightMainDiagnol(optionToMove, loc);
        secondaryLeftDiagnol(optionToMove, loc);
    }
    
    //חצי אלכסון ראשי שמאלי
    private void leftMainDiagnol(ArrayList <Location>optionToMove, Location loc)
    {
        Location temp;
        temp = new Location(loc.getRow(),loc.getCol());
        while(temp.getRow() > 0 && temp.getCol() > 0)
        {
            temp.setRow(temp.getRow()-1);
            temp.setCol(temp.getCol()-1);
            if(board[temp.getRow()][temp.getCol()] != EMPTY_PLACE)
                break;
            optionToMove.add(new Location(temp));
        }
    }
    
        //חצי אלכסון משני ימני
    private void secondaryRightDiagnol(ArrayList <Location>optionToMove, Location loc)
    {
        Location temp;
        temp = new Location(loc.getRow(),loc.getCol());
        while(temp.getRow() > 0 && temp.getCol() < BOARD_SIZE-1)
        {   
            temp.setRow(temp.getRow()-1);
            temp.setCol(temp.getCol()+1);
            if(board[temp.getRow()][temp.getCol()] != EMPTY_PLACE)
                break;
            optionToMove.add(new Location(temp));
        }
    }
    
        //חצי אלכסון ראשי ימני
    private void rightMainDiagnol(ArrayList <Location>optionToMove, Location loc)
    {
        Location temp;
        temp = new Location(loc.getRow(),loc.getCol());
        while (temp.getRow() < BOARD_SIZE-1 && temp.getCol() < BOARD_SIZE-1)
        {
            temp.setRow(temp.getRow()+1);
            temp.setCol(temp.getCol()+1);
            if(board[temp.getRow()][temp.getCol()] != EMPTY_PLACE)
                break;
            optionToMove.add(new Location(temp));
        }
    }
        
    // חצי אלכסון משני שמאלי
    private void secondaryLeftDiagnol(ArrayList <Location>optionToMove, Location loc)
    {
        Location temp;
        temp = new Location(loc.getRow(),loc.getCol());
        while(temp.getRow() < BOARD_SIZE-1 && temp.getCol() > 0)
        {
            temp.setRow(temp.getRow()+1);
            temp.setCol(temp.getCol()-1);
            if(board[temp.getRow()][temp.getCol()] != EMPTY_PLACE)
                break;
            optionToMove.add(new Location(temp));
        }
    }
    
    //מכניס לתוך הרשימה מיקומים שהעכבר יכול לזוז
    private void mouseMovment(ArrayList <Location>optionToMove, Location loc)
    {
        downVerticalLine(optionToMove, loc);
        upVerticalLine(optionToMove, loc);
        rightHorizontalLine(optionToMove, loc);
        leftHorizontalLine(optionToMove, loc);
    }
    
    //מיקומים לאורך התחתון 
    public void downVerticalLine(ArrayList <Location>optionToMove, Location loc)
    {
        Location temp;
        temp = new Location(loc.getRow(),loc.getCol());
        for (int i = temp.getRow()+1; i < BOARD_SIZE; i++)
        {
            temp.setRow(i);
            if(board[temp.getRow()][temp.getCol()] != ' ')
                break;
            optionToMove.add(new Location(temp));
        }
        
    }
    
    //מיקומים לאורך העליון
    private void upVerticalLine(ArrayList <Location>optionToMove, Location loc)
    {
        Location temp;
        temp = new Location(loc.getRow(),loc.getCol());
        for (int i = temp.getRow()-1; i >= 0; i--)
        {
            temp.setRow(i);
            if(board[temp.getRow()][temp.getCol()] != EMPTY_PLACE)
                break;
            optionToMove.add(new Location(temp));
        }
    }
    
    //מיקומים לרוחב השמאלי
    private void rightHorizontalLine(ArrayList optionToMove, Location loc)
    {
        Location temp;
        temp = new Location(loc.getRow(),loc.getCol());
        for (int i= temp.getCol()-1; i >= 0; i--)        
        {
            temp.setCol(i);
            if(board[temp.getRow()][temp.getCol()] != EMPTY_PLACE)
                break;
            optionToMove.add(new Location(temp));
        }
    }
    
    //מיקומים לרוחב הימני
    private void leftHorizontalLine(ArrayList optionToMove, Location loc)
    {
        Location temp;
        temp = new Location(loc.getRow(),loc.getCol());
        for (int i = temp.getCol()+1; i < BOARD_SIZE; i++)        
        {
            temp.setCol(i);
            if(board[temp.getRow()][temp.getCol()] != EMPTY_PLACE)
                break;
            optionToMove.add(new Location(temp));
        }
    }
    
    // עושה מהלך במשחק
    public Location makeMove(Move m)
    {
        if(m == null)
            return null;
        board[m.getDest().getRow()][m.getDest().getCol()] = board[m.getSrc().getRow()][m.getSrc().getCol()];
        board[m.getSrc().getRow()][m.getSrc().getCol()] = EMPTY_PLACE;
        updatePlaces(m);
        isAnimalBecameAfraid(m.getDest());
        return heAfraid;
    }
    
    //מעדכן את המיקומים של הכלים
    private void updatePlaces(Move m)
    {
        if(currentP.equals(WHITE))
        {
            for (int i = 0; i < currentPlacesForWhite.length; i++) 
            {
                if(currentPlacesForWhite[i].getRow() == m.getSrc().getRow() && currentPlacesForWhite[i].getCol() == m.getSrc().getCol())
                {
                    currentPlacesForWhite[i].setRow(m.getDest().getRow());
                    currentPlacesForWhite[i].setCol(m.getDest().getCol());
                    break;
                }
            }
       }
       else
        {
            for (int i = 0; i < currentPlacesForBlack.length; i++)             
            {
               if(currentPlacesForBlack[i].getRow() == m.getSrc().getRow() && currentPlacesForBlack[i].getCol() == m.getSrc().getCol())
               {
                   currentPlacesForBlack[i].setRow(m.getDest().getRow());
                   currentPlacesForBlack[i].setCol(m.getDest().getCol());
                   break;
               }
           }
       }
    }
    
    //בודק אם יש איום על אחד הכלים אחרי מהלך
    private void isAnimalBecameAfraid(Location dest)
    {
        heAfraid = null;
        switch(board[dest.getRow()][dest.getCol()])
        {
            case(BLACK_ELEPHANT):checkAfraidNearBlackElephant(dest);
                      break;
            case(WHITE_ELEPHANT):checkAfraidNearWhiteElephant(dest);
                      break;
            case(BLACK_MOUSE):checkAfraidNearBlackMouse(dest);
                      break;
            case(WHITE_MOUSE):checkAfraidNearWhiteMouse(dest);
                      break;
            case(BLACK_LION):checkAfraidNearBlackLion(dest);
                      break;
            case(WHITE_LION):checkAfraidNearWhiteLion(dest);
        }
    }
    
    //בודק אם התזוזה של הפיל השחור הפחידה את אחד האריות הלבנות
    private void checkAfraidNearBlackElephant(Location loc)
    {
        ArrayList<Location> aroundAnimal;
        aroundAnimal = new ArrayList(locationAroundAnimal(loc));
        for (int i = 0; i < aroundAnimal.size(); i++)            
        {
            if(aroundAnimal.get(i).getRow() <= 9 && aroundAnimal.get(i).getCol() <= 9 && aroundAnimal.get(i).getRow() >= 0 && aroundAnimal.get(i).getCol() >= 0)
            {
                if(board[aroundAnimal.get(i).getRow()][aroundAnimal.get(i).getCol()] == WHITE_LION)
                {
                    heAfraid = aroundAnimal.get(i);
                    return;
                }
            }
        }
    }
    
    //בודק אם התזוזה של הפיל הלבן הפחידה את אחד האריות השחורות
    private void checkAfraidNearWhiteElephant(Location loc)
    {
        ArrayList<Location> aroundAnimal;
        aroundAnimal = new ArrayList(locationAroundAnimal(loc));
        for (int i = 0; i < aroundAnimal.size(); i++)            
        {
            if(aroundAnimal.get(i).getRow() <= 9 && aroundAnimal.get(i).getCol() <= 9 && aroundAnimal.get(i).getRow() >= 0 && aroundAnimal.get(i).getCol() >= 0)
            {
                if(board[aroundAnimal.get(i).getRow()][aroundAnimal.get(i).getCol()] == BLACK_LION)
                {
                    heAfraid = aroundAnimal.get(i);
                    return;
                }
            }
        }
    }
    
    //בודק אם התזוזה של העכבר השחור מפחידה את הפילים השחורים
    private void checkAfraidNearBlackMouse(Location loc)
    {
        ArrayList<Location> aroundAnimal;
        aroundAnimal = new ArrayList(locationAroundAnimal(loc));
        for (int i = 0; i < aroundAnimal.size(); i++)
        {
            if(aroundAnimal.get(i).getRow() <= 9 && aroundAnimal.get(i).getCol() <= 9 && aroundAnimal.get(i).getRow() >= 0 && aroundAnimal.get(i).getCol() >= 0)
            {
                if(board[aroundAnimal.get(i).getRow()][aroundAnimal.get(i).getCol()] == WHITE_ELEPHANT)
                {
                    heAfraid = aroundAnimal.get(i);
                    return;
                }
            }
        }
    }
    
    //בודק אם התזוזה של העכבר הלבן מפחידה את הפילים הלבנים
    private void checkAfraidNearWhiteMouse(Location loc)
    {
        ArrayList<Location> aroundAnimal;
        aroundAnimal = new ArrayList(locationAroundAnimal(loc));
        for (int i = 0; i < aroundAnimal.size(); i++)            
        {
            if(aroundAnimal.get(i).getRow() <= 9 && aroundAnimal.get(i).getCol() <= 9 && aroundAnimal.get(i).getRow() >= 0 && aroundAnimal.get(i).getCol() >= 0)
            {
                if(board[aroundAnimal.get(i).getRow()][aroundAnimal.get(i).getCol()] == BLACK_ELEPHANT)
                {
                    heAfraid = aroundAnimal.get(i);
                    return;
                }
            }
        }
    }
    
    //בודק אם התזוזה של האריה השחור מפחידה את אחד העכברים הלבנים
    private void checkAfraidNearBlackLion(Location loc)
    {
        ArrayList<Location> aroundAnimal;
        aroundAnimal = new ArrayList(locationAroundAnimal(loc));
        for (int i = 0; i < aroundAnimal.size(); i++)            
        {
            if(aroundAnimal.get(i).getRow() <= 9 && aroundAnimal.get(i).getCol() <= 9 && aroundAnimal.get(i).getRow() >= 0 && aroundAnimal.get(i).getCol() >= 0)
            {
                if(board[aroundAnimal.get(i).getRow()][aroundAnimal.get(i).getCol()] == WHITE_MOUSE)
                {
                    heAfraid = aroundAnimal.get(i);
                    return;
                }
            }
        }
    }
    
    //בודק אם התזוזה של האריה הלבן מפחידה את אחד העכברים השחורים
    private void checkAfraidNearWhiteLion(Location loc)
    {
        ArrayList<Location> aroundAnimal;
        aroundAnimal = new ArrayList(locationAroundAnimal(loc));
        for (int i = 0; i < aroundAnimal.size(); i++)            
        {
            if(aroundAnimal.get(i).getRow() <= 9 && aroundAnimal.get(i).getCol() <= 9 && aroundAnimal.get(i).getRow() >= 0 && aroundAnimal.get(i).getCol() >= 0)
            {
                if(board[aroundAnimal.get(i).getRow()][aroundAnimal.get(i).getCol()] == BLACK_MOUSE)
                {
                    heAfraid = aroundAnimal.get(i);
                    return;
                }
            }
        }
    }
        
    //מחזיר מערך עם מיקומים מסביב כלי אחרי מהלך של שחקן
    public ArrayList locationAroundAnimal(Location loc)
    {
        ArrayList<Location> aroundAnimal = new ArrayList();
        aroundAnimal.add(new Location(loc.getRow()-1,loc.getCol()-1));//שמאלית עליונה
        aroundAnimal.add(new Location (loc.getRow()-1,loc.getCol()));//אמצעית עליונה
        aroundAnimal.add(new Location(loc.getRow()-1,loc.getCol()+1));//ימנית עליונה
        aroundAnimal.add(new Location(loc.getRow(),loc.getCol()-1));//שמאלית אמצעית
        aroundAnimal.add(new Location(loc.getRow(),loc.getCol()+1));//ימנית אמצעית
        aroundAnimal.add(new Location(loc.getRow()+1,loc.getCol()-1));//שמאלית תחתונה
        aroundAnimal.add(new Location(loc.getRow()+1,loc.getCol()));//אמצעית תחתונה
        aroundAnimal.add(new Location(loc.getRow()+1,loc.getCol()+1));//ימנית תחתונה
        return aroundAnimal;
    }

   // מחליפה תור
    public void switchTurn()
    {
        if(currentP.equals(WHITE))
            currentP = BLACK;
        else
             currentP = WHITE;
    }
    
    //בודקת נצחון
    public boolean checkWin()
    {
        int count=0, count2  = 0;
        for (int i = 0; i < WATER_HOLES.length; i++)        
        {
            switch(board[WATER_HOLES[i].getRow()][WATER_HOLES[i].getCol()])
            {
                case(EMPTY_PLACE):
                    break;
                case(WHITE_ELEPHANT):
                case(WHITE_LION):
                case(WHITE_MOUSE):
                     count++;
                     break;
                case(BLACK_ELEPHANT):
                case(BLACK_LION):
                case(BLACK_MOUSE):
                     count2++;
                     break;
            }
        }
        if(count == 3 || count2 == 3)
            return true;
        return false;
    }
    
    // מדפיסה את המטריצה הלוגית
    @Override
    public String toString()
    {
        String str = "";
        for (int i = 0; i < 10; i++)        
        {
            for (int j = 0; j < 10; j++)            
            {
                if (board[i][j] == EMPTY_PLACE)
                    str += '-';
                else str += board[i][j];
            }
            str+= '\n';
        }
         str += "\ncurrentP=" + currentP + "\n";
        return str;
    }
}