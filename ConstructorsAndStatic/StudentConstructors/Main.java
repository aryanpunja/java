class Student
{
    String sname;
    int[] marks;
    int total;
    double avg;

    // default constructor
    Student()
    {
        sname = "Unknown";
        marks = new int[3];
    }

    // parameterized constructor
    Student(String sname, int[] marks)
    {
        this.sname = sname;
        this.marks = marks;
    }

    void compute()
    {
        total = 0;
        for(int mark : marks)
        {
            total += mark;
        }
        avg = marks.length == 0 ? 0 : (double) total / marks.length;
    }

    void display()
    {
        compute();
        System.out.printf("Name: %s, Total: %d, Average: %.2f\n", sname, total, avg);
    }
}

public class Main
{
    public static void main(String[] args)
    {
        Student first = new Student();
        Student second = new Student("Asha", new int[] {80, 75, 90});

        first.display();
        second.display();
    }
}
