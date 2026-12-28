import java.util.Scanner;

class Length
{
    int feet, inch;

    Length(int feet,int inch)
    {
        this.feet = feet;
        this.inch = inch;
    }

    void addLength(Length l1, Length l2)
    {
        inch = l1.inch + l2.inch;
        feet = l1.feet + l2.feet;
        if(inch >= 12)
        {
            feet = feet + inch/12;
            inch = inch%12;
        }
    }

    void display()
    {
        System.out.printf("%d ft %d in\n",feet,inch);
    }

}

public class LengthDemo
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("--Length 1--");
        System.out.print("Feet(s) = ");
        int f1 = sc.nextInt();
        System.out.print("Inch(s) = ");
        int i1 = sc.nextInt();
        System.out.println();
        System.out.println("--Length 2--");
        System.out.print("Feet(s) = ");
        int f2 = sc.nextInt();
        System.out.print("Inch(s) = ");
        int i2 = sc.nextInt();

        Length l1 = new Length(f1,i1);
        Length l2 = new Length(f2,i2);
        Length l3 = new Length(0, 0);

        l3.addLength(l1, l2);
        l3.display();

        sc.close();
    }
}
