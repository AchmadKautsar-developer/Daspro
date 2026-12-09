import java.util.Scanner;

public class Percobaan3 {
    static double hitungLaba(double saldo, int tahun, double persenLaba) {
        if (tahun == 0) {
            return saldo;
        } else {
            return hitungLaba(saldo, tahun - 1, persenLaba) * (1.0 + (persenLaba / 100.0));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Jumlah saldo awal : ");
        double saldoAwal = sc.nextDouble();
        System.out.print("Lamanya investasi (tahun) : ");
        int tahun = sc.nextInt();

        // Uji default 11%
        System.out.printf("Saldo setelah %d tahun (11%%): %.2f%n", tahun, hitungLaba(saldoAwal, tahun, 11.0));

        // Uji perbandingan 5% dan 10% (misal saldoAwal = 100000, tahun = 3)
        System.out.printf("Saldo 3 tahun (bunga 5%%)  : %.2f%n", hitungLaba(100000, 3, 5.0));
        System.out.printf("Saldo 3 tahun (bunga 10%%) : %.2f%n", hitungLaba(100000, 3, 10.0));

        sc.close();
    }
}