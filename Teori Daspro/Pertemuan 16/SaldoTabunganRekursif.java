import java.util.Scanner;

public class SaldoTabunganRekursif {
    static double hitungSaldo(double saldoAwal, int tahun) {
        if (tahun == 0) {
            return saldoAwal;
        } else {
            return hitungSaldo(saldoAwal, tahun - 1) * 1.05;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan saldo awal: ");
        double saldoAwal = sc.nextDouble();
        System.out.print("Masukkan lama menabung (tahun): ");
        int tahun = sc.nextInt();

        double saldoAkhir = hitungSaldo(saldoAwal, tahun);
        System.out.printf("Saldo setelah %d tahun: %.2f%n", tahun, saldoAkhir);
        sc.close();
    }
}