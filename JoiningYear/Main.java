import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Reg. No. : ");
        long reg = scanner.nextLong();

        if(reg < 100000000 || reg > 999999999)
        {
            System.out.println("Reg. No. must be 9 digits!");
            System.exit(1);
        }

        long year = 2000 + reg / 10000000;

        System.out.println("Year of Joining: " + year);

        scanner.close();
    }
}
