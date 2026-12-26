import java.util.Scanner;

public class Main
{
    static boolean Palindrome(int num)
    {
        int digit, rev = 0;

        int n = num;

        while(n > 0)
        {
            digit = n % 10;
            rev = rev*10 + digit;
            n /= 10;
        }

        if(num == rev)
        {
            return true;
        }
        else
        {
            return false;
        }
    }


    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("No.: ");
        int num = sc.nextInt();

        if(Palindrome(num))
        {
            System.out.println("Palindrome");
        }
        else
        {
            System.out.println("Not a palindrome");
        }

        sc.close();
    }
}
