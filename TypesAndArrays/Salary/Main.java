import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Hours worked: ");
        double hours = scanner.nextDouble();
        System.out.print("Hourly rate: ");
        double rate = scanner.nextDouble();

        if(hours < 0 || rate < 0)
        {
            System.out.println("Invalid Input!");
            System.exit(1);
        }

        double salary;

        if(hours <= 40)
        {
            salary = hours * rate;
        }
        else
        {
            salary = 40 * rate + (hours - 40) * rate * 1.5;
        }

        System.out.printf("Salary = %.2f\n", salary);
        scanner.close();
    }
}
