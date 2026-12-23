import java.util.Scanner;

class Employee
{
    String Ename;
    int Eid;
    double Basic;
    double DA;
    double IT;
    double Gross_Sal;
    double Net_Sal;

    void read(Scanner sc)
    {
        sc.nextLine(); // absorbs the leftover enter

        System.out.print("Employee Name: ");
        Ename = sc.nextLine();
        System.out.print("Employee ID: ");
        Eid = sc.nextInt();
        System.out.print("Base Salary: ");
        Basic = sc.nextDouble();
    }

    void compute_net_sal()
    {
        DA = 0.52*Basic;
        Gross_Sal = Basic + DA;
        IT = 0.3*Gross_Sal;
        Net_Sal = Gross_Sal - IT;
    }

    void display()
    {
        System.out.printf("Employee Name: %s\n",Ename);
        System.out.printf("Employee ID: %d\n",Eid);
        System.out.printf("Net Salary: %.2f\n",Net_Sal);
    }
}

public class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("No. of Employees: ");
        int n = sc.nextInt();

        Employee[] emp = new Employee[n];
        for(int i = 0; i < n; i++)
        {
            emp[i] = new Employee();
            emp[i].read(sc);
            emp[i].compute_net_sal();
        }

        for(Employee i : emp)
        {
            i.display();
        }

        sc.close();
    }
}
