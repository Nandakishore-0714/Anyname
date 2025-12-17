package fibonacci;
import java.util.*;

public class FibanocciSeriesIR {

    int fibonacciRecursive(int n) {
        if (n == 0)
            return 0;
        if (n == 1)
            return 1;
        return fibonacciRecursive(n - 1) + fibonacciRecursive(n - 2);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        FibanocciSeriesIR FIR = new FibanocciSeriesIR();

        System.out.print("Enter number of terms: ");
        int n = sc.nextInt();

        int a = 0, b = 1;
        System.out.print("Fibonacci series using iteration: ");
        for (int i = 1; i <= n; i++) {
            System.out.print(a + " ");
            int next = a + b;
            a = b;
            b = next;
        }
        System.out.println();
        
        System.out.print("Fibonacci series using recursion: ");
        for (int i = 0; i < n; i++) {
            System.out.print(FIR.fibonacciRecursive(i) + " ");
        }
    }
}
