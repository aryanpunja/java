import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Distance: ");
        int dist = scanner.nextInt();

        int fare = 0;

        if(dist > 5)
        {
            fare += 5*10;
            dist -= 5;
            if(dist > 0)
            {
                if(dist <= 15)
                {
                    fare += dist*8;
                }
                else
                {
                    dist -= 15;
                    fare += 15*8 + dist*5;
                }
            }
        }
        else
        {
            fare += dist*10;
        }

        System.out.printf("Fare: %d",fare);

        scanner.close();
    }
}
