import java.util.Scanner;

class Employee
{
    String name;
    int id;
    double basic;

    // default constructor
    Employee()
    {
        name = "Unknown";
        id = 0;
        basic = 0;
    }

    // parameterised constructor
    Employee(String name, int id, double basic)
    {
        this.name = name;
        this.id = id;
        this.basic = basic;
    }

    double netSalary()
    {
        double gross = basic + 0.52 * basic;
        return gross - 0.3 * gross;
    }

    void display()
    {
        System.out.printf("Name: %s, ID: %d, Basic: %.2f, Net Salary: %.2f\n", name, id, basic, netSalary());
    }
}

public class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Employee Name: ");
        String name = sc.nextLine();
        System.out.print("Employee ID: ");
        int id = sc.nextInt();
        System.out.print("Basic Salary: ");
        double basic = sc.nextDouble();

        Employee first = new Employee();
        Employee second = new Employee(name, id, basic);

        first.display();
        second.display();

        sc.close();
    }
}
