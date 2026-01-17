package final_ver;

import java.io.Serializable;

public class Location implements Serializable
{
    // תכונות אלו שמגדירים איפה ישמרו הנתונים של הטיפוס
    private int row;    // נשמור את מספר השורה
    private int col;    // נשמור את מספר העמודה
    
    public Location()
    {
    }
    // Constructor פעולה בונה
    public Location(int row, int col)
    {
        this.row = row;
        this.col = col;
    }
    
    // Copy Constractor פעולה בונה מעתיקה
    public Location(Location loc)
    {
        this.row = loc.row;
        this.col = loc.col;
    }
    
    // פעולה מאחזרת את ערך השורה
    public int getRow()
    {
        return row;
    }
    
    // פעולה מאחזרת את ערך העמודה של המיקום
    public int getCol()
    {
        return col;
    }

    // פעולה מעדכנת את ערך העמודה במיקום
    public void setCol(int col)
    {
	this.col = col;
    }  

    // פעולה מעדכנת את ערך השורה במיקום
    public void setRow(int row)
    {
	this.row = row;
    }  
    
    //משווה בין לוקיישנים
    public boolean isEqual(Location loc)
    {
        if(this.row == loc.getRow() && this.col == loc.getCol())
            return true;
        return false;
    }

    // הפעולה מחזירה מחרוזת המתארת את המיקום
    @Override
    public String toString()
    {
        return "("+row+","+col+")";
    }
}