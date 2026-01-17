package final_ver;


public class MoveMinMax extends Move
{
    private double score;
    private int depth;
    
    public MoveMinMax(Location src, Location dest, double score,int depth)
    {
        super(src, dest);
        this.score=score;
        this.depth=depth;
    }
    
    public MoveMinMax(MoveMinMax m)
    {
        super(m.getSrc(), m.getDest());
        this.score= m.getScore();
        this.depth= m.getDepth();
    }
    
    public MoveMinMax(double score, int depth)
    {
        this.score= score;
        this.depth= depth;
    }
    
    public MoveMinMax(){}
    
    //מחזיר את הניקוד של המהלך
    public double getScore()
    {
        return score;
    }

    //מגדיר את הניקוד של המהלך
    public void setScore(double score)
    {
        this.score = score;
    }

    //מחזיר עומק
    public int getDepth() {
        return depth;
    }

    //מגדיר עומק
    public void setDepth(int depth) {
        this.depth = depth;
    }

    @Override
    public String toString() {
        return "MoveMinMax{" + super.toString() + " score=" + score + ", depth=" + depth + '}';
    }
    
}
