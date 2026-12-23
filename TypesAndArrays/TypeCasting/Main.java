public class Main
{
    public static void main(String[] args)
    {
        // int to double: widening, done automatically
        int a = 10;
        double b = a;
        System.out.println(b);

        // double to int without a cast does not compile (lossy conversion)
        // double c = 10.5;
        // int d = c;

        // double to int with a cast: the fraction is dropped
        double x = 10.5;
        int y = (int) x;
        System.out.println(y);
    }
}
