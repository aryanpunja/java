import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        int[][] mat = new int[100][100];

        System.out.print("Order of matrix: ");
        int n = scanner.nextInt();

        if(n < 1)
        {
            System.out.print("Invalid Order!");
            System.exit(1);
        }

        System.out.print("Elements of matrix: ");
        for(int i = 0; i < n; i++)
        {
            for(int j = 0; j < n; j++)
            {
                mat[i][j] = scanner.nextInt();
            }
        }

        int k = n - 1;
        int counter = 0;
        int sum = 0;

        int[] nonprin = new int[100];

        System.out.print("Non Principal Diagonal Elements: ");               
        for(int i = 0; i < n; i++)
        {
            for(int j = 0; j < n; j++)
            {
                if(j == k)
                {
                    System.out.printf("%d ",mat[i][j]); 
                    sum += mat[i][j];              
                    k--;
                }
            }
        }

        System.out.println();
        System.out.printf("Sum = %d", sum);
                
        scanner.close();
    }
}
