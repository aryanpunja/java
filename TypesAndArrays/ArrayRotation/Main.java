import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Number of elements: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        System.out.println("Enter the elements-");
        for(int i = 0; i < n; i++)
        {
            a[i] = sc.nextInt();
        }

        System.out.print("Rotation factor: ");
        int k = sc.nextInt();
        k %= n;

        System.out.print("Direction(L/R): ");
        String dir = sc.next();

        if(dir.equalsIgnoreCase("L"))
        {
            k = n - k;
        }

        int[] b = new int[n];

        for(int i = 0; i < n; i++)
        {
            b[(i + k)%n] = a[i];
        }

        System.out.println("Rotated array-");
        for(int i = 0; i < n; i++)
        {
            System.out.print(b[i]);
            System.out.print(" ");
        }
        System.out.println();

        sc.close();
    }
}
