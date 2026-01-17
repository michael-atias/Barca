package final_ver;


public class Move
{
    //תכונות
    private Location src;
    private Location dest;
    
    //קונסטרקטור
    public Move(Location src, Location dest)
    {
        this.src = new Location(src);
        this.dest = new Location(dest);
    }
        
    //פעולה בונה מעתיקה למוב
    public Move(Move move)
    {
        src = new Location(move.getSrc());
        dest = new Location(move.getDest());
    }

    public Move(){}
    
    //מחזיר מיקום מקור
    public Location getSrc()
    {
        return src;
    }
    
    //מחזיר מיקום יעד
    public Location getDest()
    {
        return dest;
    }

    //מגדיר את המיקום מקור
    public void setSrc(Location src)
    {
        this.src = new Location(src);
    }

    //מגדיר את מיקום היעד
    public void setDest(Location dest)
    {
        this.dest = new Location(dest);
    }
    
    //משווה בין מובים
    public boolean campareMove(Move move)
    {
        if(this.src.isEqual(move.getSrc()) && this.dest.isEqual(move.getDest()))
            return true;
        return false;
    }

    @Override
    public String toString()
    {
        return "Move{" + "src= " + src + " ,dest= " + dest + '}';
    }
}