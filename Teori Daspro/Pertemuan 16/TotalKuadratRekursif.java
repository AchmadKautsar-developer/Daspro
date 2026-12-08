import java.util.Scanner;

public class TotalKuadratRekursif {
    static int totalKuadrat(int n) {
        if (n <= 0) {
            return 0;
        } else {
            return (n * n) + totalKuadrat(n - 1);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan nilai N: ");
        int n = sc.nextInt();

        int hasil = totalKuadrat(n);
        System.out.println("Total kuadrat 1^2 + ... + " + n + "^2 = " + hasil);
        sc.close();
    }
}