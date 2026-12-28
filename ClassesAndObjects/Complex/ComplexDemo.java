import java.util.Scanner;

class Complex
{
    int a,b;

    Complex(int a, int b)
    {
        this.a = a;
        this.b = b;
    }

    void display()
    {
        System.out.printf("%d + i%d",a,b);
    }
}

public class ComplexDemo
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Real part: ");
        int a = sc.nextInt();

        System.out.print("Imaginary part: ");
        int b = sc.nextInt();

        Complex c = new Complex(a, b);
        c.display();

        sc.close();
    }
}
