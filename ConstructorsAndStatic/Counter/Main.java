class Counter
{
    static int count;

    Counter()
    {
        count++;
    }

    static void showCount()
    {
        System.out.printf("No. of objects = %d\n",count);
    }
}

public class Main
{
    public static void main(String[] args)
    {
        Counter a = new Counter();
        Counter.showCount();
        Counter b = new Counter();
        Counter.showCount();
        Counter c = new Counter();
        Counter.showCount();
        Counter d = new Counter();
        Counter.showCount();
    }
}
