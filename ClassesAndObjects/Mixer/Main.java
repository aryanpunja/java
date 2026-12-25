import java.util.Scanner;

class Mixer
{
    int arr[];

    void accept(Scanner sc)
    {
        System.out.print("Array size: ");
        int len = sc.nextInt();

        arr = new int[len];

        System.out.print("Elements: ");
        for(int i = 0; i < len; i++)
        {
            arr[i] = sc.nextInt();
        }
    }

    Mixer mix(Mixer A)
    {
        Mixer r = new Mixer();
        r.arr = new int[arr.length + A.arr.length];

        int i = 0, j = 0, k = 0;

        while(i < arr.length && j < A.arr.length)
        {
            if(arr[i] < A.arr[j])
            {
                r.arr[k] = arr[i];
                i++;
            }
            else
            {
                r.arr[k] = A.arr[j];
                j++;
            }
            k++;
        }

        while(i < arr.length)
        {
            r.arr[k] = arr[i];
            i++;
            k++;
        }

        while(j < A.arr.length)
        {
            r.arr[k] = A.arr[j];
            j++;
            k++;
        }

        return r;
    }

    void display()
    {
        for(int x : arr)
        {
            System.out.print(x + " ");
        }
        System.out.println();
    }
}

public class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        Mixer m1 = new Mixer();
        Mixer m2 = new Mixer();

        m1.accept(sc);
        m2.accept(sc);

        Mixer m3 = m1.mix(m2);

        System.out.print("Merged array: ");
        m3.display();

        sc.close();
    }
}
