import java.util.Scanner;

public class Main
{
    static long fact(int n)
    {
        if(n == 0 || n == 1)
        {
            return 1;
        }

        return n * fact(n - 1);
    }

    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        System.out.print("N = ");
        int n = scanner.nextInt();

        if(n < 0 || n > 20)
        {
            System.out.println("Enter valid number!");
            System.exit(1);
        }

        System.out.printf("Factorial of %d = %d",n,fact(n));               

        scanner.close();
    }
}
