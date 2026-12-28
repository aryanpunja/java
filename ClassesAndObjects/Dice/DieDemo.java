class Die
{
    private int sideUp;

    void roll()
    {
        sideUp = (int)(Math.random()*6) + 1; 
    }
 
    int getSideUp()
    {
        return sideUp;
    }
}

public class DieDemo
{
    
    public static void main(String[] args)
    {
        Die d1 = new Die();
        Die d2 = new Die();

        d1.roll();
        d2.roll();

        int f1 = d1.getSideUp();
        int f2 = d2.getSideUp();

        System.out.printf("Face 1 -> %d , Face 2 -> %d\nSum = %d\n",f1,f2,f1 + f2);
    }
}
