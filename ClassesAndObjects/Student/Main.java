import java.util.Scanner;

class Student
{
    String sname;
    int[] marks;
    int total;
    double avg;

    void assign(String name, int[] m)
    {
        sname = name;
        marks = m;
    }

    void compute()
    {
        total = 0;
        for(int mark : marks)
        {
            total += mark;
        }
        avg = (double) total / marks.length;
    }

    void display()
    {
        System.out.println("Name: " + sname);
        System.out.print("Marks: ");
        for(int mark : marks)
        {
            System.out.print(mark + " ");
        }
        System.out.printf("\nTotal = %d\nAverage = %.2f\n", total, avg);
    }
}

public class Main
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("Number of subjects: ");
        int n = scanner.nextInt();

        if(n < 1)
        {
            System.out.println("Invalid Input!");
            System.exit(1);
        }

        int[] marks = new int[n];
        for(int i = 0; i < n; i++)
        {
            System.out.printf("Marks in subject %d: ", i + 1);
            marks[i] = scanner.nextInt();
        }

        Student s = new Student();
        s.assign(name, marks);
        s.compute();
        s.display();
        scanner.close();
    }
}
