package UAS_DASPRO_264107020266;
import java.util.Scanner;

public class rekursif_01_Kautsar {
    public static long faktorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }
        return n * faktorial(n - 1);
    }

    public static int fibonacci(int n) {
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan n (1-20): ");
        int n = sc.nextInt();

        if (n < 1 || n > 20) {
            System.out.println("Error: n harus 1 sampai 20");
            sc.close();
            return;
        }

        System.out.println(n + "! = " + faktorial(n));
        System.out.print("Fibonacci: ");
        for (int i = 0; i < n; i++) {
            System.out.print(fibonacci(i) + (i < n - 1 ? " " : ""));
        }
        System.out.println();

        sc.close();
    }
}
