import java.util.Scanner;

class BankAccount
{
    String name;
    int accno;
    String acctype;
    static double rateofint = 8;
    double balance;
    double amount;

    BankAccount(String name,int accno,String acctype,double balance,double amount)
    {
        this.name = name;
        this.accno = accno;
        this.acctype = acctype;
        this.balance = balance;
        this.amount = amount;
    }

    BankAccount()
    {
        this.name = "Not Entered";
        this.accno = 404;
        this.acctype = "Not Entered";
        this.balance = 0;
        this.amount = 0;
    }

    void deposit(double amount)
    {
        balance += amount;
    }

    void withdraw(double amount)
    {
        if(amount > balance)
        {
            System.out.println("Insufficient Balance!");
            System.exit(1);
        }

        if(balance - amount < 1000)
        {
            System.out.println("Minimum Balance = $1000\n");
            System.exit(1);
        }

        balance -= amount;
    }

    void display()
    {
        System.out.println();
        System.out.printf("Name: %s\n",name);
        System.out.printf("Account No. : %d\n",accno);
        System.out.printf("Account Type: %s\n",acctype);
        System.out.printf("Remaining Balance = %.2f\n",balance);
    }

    static void rateofint(double balance)
    {
        System.out.printf("Rate of interest: %.2f%%\n",rateofint);
        System.out.printf("Interest per year = %.2f\n",rateofint*balance/100);
    }
}

public class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("--Banking Details--");

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Account No. : ");
        int accno = sc.nextInt();

        sc.nextLine();

        System.out.print("Account Type: ");
        String acctype = sc.nextLine();

        System.out.print("Balance = ");
        double balance = sc.nextDouble();

        System.out.print("Amount = ");
        double amount = sc.nextDouble();

        System.out.print("Deposit/Withdraw: ");
        String choice = sc.next().toLowerCase();

        BankAccount b = new BankAccount(name, accno, acctype, balance,amount);


        if(choice.equalsIgnoreCase("withdraw"))
        {
            b.withdraw(amount);
        }
        else if(choice.equalsIgnoreCase("deposit"))
        {
            b.deposit(amount);
        }

        b.display();
        BankAccount.rateofint(b.balance);

        BankAccount c = new BankAccount();
        c.display();

        sc.close();
    }
}
