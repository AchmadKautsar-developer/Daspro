import java.util.Scanner;

public class FibonacciRekursif {
    static int fibonacci(int k) {
        if (k == 1 || k == 2) {
            return 1;
        } else {
            return fibonacci(k - 1) + fibonacci(k - 2);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan jumlah bilangan Fibonacci (N): ");
        int n = sc.nextInt();

        System.out.print("Deret Fibonacci: ");
        for (int i = 1; i <= n; i++) {
            System.out.print(fibonacci(i) + (i < n ? ", " : ""));
        }
        System.out.println();
        sc.close();
    }
}