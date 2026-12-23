import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Number of products: ");
        int n = scanner.nextInt();

        if(n < 1)
        {
            System.out.println("Invalid Input!");
            System.exit(1);
        }

        String[] names = new String[n];
        double[] prices = new double[n];
        int[] stock = new int[n];

        for(int i = 0; i < n; i++)
        {
            System.out.printf("Name, price and quantity of product %d: ", i + 1);
            names[i] = scanner.next();
            prices[i] = scanner.nextDouble();
            stock[i] = scanner.nextInt();

            if(prices[i] < 0 || stock[i] < 0)
            {
                System.out.println("Invalid Input!");
                System.exit(1);
            }
        }

        double total = 0;

        while(true)
        {
            System.out.print("Product number to buy (0 to finish): ");
            int choice = scanner.nextInt();

            if(choice == 0)
            {
                break;
            }
            if(choice < 1 || choice > n)
            {
                System.out.println("No such product");
                continue;
            }

            int i = choice - 1;
            System.out.print("Quantity: ");
            int wanted = scanner.nextInt();

            if(wanted < 1 || wanted > stock[i])
            {
                System.out.printf("Only %d in stock\n", stock[i]);
                continue;
            }

            stock[i] -= wanted;
            double cost = wanted * prices[i];
            total += cost;
            System.out.printf("%s x %d = %.2f\n", names[i], wanted, cost);
        }

        System.out.printf("Total bill = %.2f\n", total);
        scanner.close();
    }
}
