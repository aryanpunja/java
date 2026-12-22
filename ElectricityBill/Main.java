import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        int totunits = 0;

        for(int i = 0; i < 7; i++)
        {
            int units = 0;
            System.out.printf("Unit consumption Day %d:",i +  1);
            units = scanner.nextInt();
            if(units < 0)
            {
                System.out.println("Invalid Input!");
                System.exit(1);
            }
            totunits += units;
        }

        int flag = 2;

        if(totunits <= 100)
        {
            flag = 0;
        }
        else if (totunits <= 200)
        {
            flag = 1;
        }

        // Assumption: slab-wise billing
        switch(flag)
        {
            case 0 -> System.out.printf("Bill = %d ",totunits*7);
            case 1 -> System.out.printf("Bill = %d ",700 + (totunits - 100)*8);
            default -> System.out.printf("Bill = %d ",1500 + (totunits - 200)*10);
        }

        scanner.close();
    }
}
