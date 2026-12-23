import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Day: ");
        int day = scanner.nextInt();
        System.out.print("Month: ");
        int month = scanner.nextInt();
        System.out.print("Year: ");
        int year = scanner.nextInt();

        boolean leap = year % 400 == 0 || (year % 4 == 0 && year % 100 != 0);

        int maxdays = 31;

        if(month == 2)
        {
            maxdays = leap ? 29 : 28;
        }
        else if(month == 4 || month == 6 || month == 9 || month == 11)
        {
            maxdays = 30;
        }

        if(month < 1 || month > 12 || year < 1 || day < 1 || day > maxdays)
        {
            System.out.println("Invalid Date!");
            System.exit(1);
        }

        System.out.println("Date of Birth: " + day + "/" + month + "/" + year);
        System.out.println("Date of Retirement: " + day + "/" + month + "/" + (year + 60));

        scanner.close();
    }
}
