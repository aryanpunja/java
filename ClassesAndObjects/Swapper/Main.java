import java.util.Scanner;

class Swapper
{
    int x, y;

    Swapper(int x, int y)
    {
        this.x = x;
        this.y = y;
    }

    int getX()
    {
        return x;
    }

    int getY()
    {
        return y;
    }

    void swap()
    {
        int temp = x;
        x = y;
        y = temp;
    }
}

public class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("x: ");
        int x = sc.nextInt();

        System.out.print("y: ");
        int y = sc.nextInt();

        Swapper s = new Swapper(x, y);
        s.swap();

        System.out.println("x = " + s.getX() + ", y = " + s.getY());

        sc.close();
    }
}
