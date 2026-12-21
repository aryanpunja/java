import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Reg. No. : ");
        int reg = scanner.nextInt();

        reg = reg/10000000;
        reg += 2000;

        System.out.println("Year of Joining: " + reg);

        scanner.close();
    }
}
