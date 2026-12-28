import java.util.Scanner;

class Swapper
{
    int x, y;

    int getX()
    {
        return x;
    }

    int getY()
    {
        return y;
    }

    Swapper(int x, int y)
    {
        this.x = x;
        this.y = y;
    }

    void swap()
    {
        int temp = x;
        x = y;
        y = temp;
    }
}

public class SwapperDemo
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("x: ");
        int x = sc.nextInt();

        System.out.print("y: ");
        int y = sc.nextInt();

        Swapper Swap = new Swapper(x, y);
        Swap.swap();

        System.out.printf("x = %d and y = %d",Swap.getX(),Swap.getY());

        sc.close();
    }
}
