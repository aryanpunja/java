import java.util.Scanner;

class Student
{
    class Subject
    {
        String subjectName;
        int marks;

        void assign(String name, int m)
        {
            subjectName = name;
            marks = m;
        }

        void display()
        {
            System.out.println(subjectName + ": " + marks);
        }
    }

    String sname;
    Subject[] subjects;
    int count;
    int total;
    double avg;

    Student(String name, int size)
    {
        sname = name;
        subjects = new Subject[size];
    }

    void addSubject(String name, int marks)
    {
        subjects[count] = new Subject();
        subjects[count].assign(name, marks);
        count++;
    }

    void compute()
    {
        total = 0;
        for(int i = 0; i < count; i++)
        {
            total += subjects[i].marks;
        }
        avg = count == 0 ? 0 : (double) total / count;
    }

    void display()
    {
        System.out.println("Name: " + sname);
        for(int i = 0; i < count; i++)
        {
            subjects[i].display();
        }
        System.out.printf("Total = %d\nAverage = %.2f\n", total, avg);
    }
}

public class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Number of subjects: ");
        int n = sc.nextInt();

        if(n < 1)
        {
            System.out.println("Invalid Input!");
            System.exit(1);
        }

        Student s = new Student(name, n);

        for(int i = 0; i < n; i++)
        {
            sc.nextLine(); // absorbs the leftover enter
            System.out.printf("Name of subject %d: ", i + 1);
            String subject = sc.nextLine();
            System.out.print("Marks: ");
            int marks = sc.nextInt();
            s.addSubject(subject, marks);
        }

        s.compute();
        s.display();
        sc.close();
    }
}
