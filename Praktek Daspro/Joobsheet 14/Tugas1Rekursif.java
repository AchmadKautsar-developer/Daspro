import java.util.Scanner;

public class Tugas1Rekursif {
    static int sukuKe(int k, boolean ganjil) {
        return ganjil ? (2 * k - 1) : (2 * k);
    }

    static int totalRekursif(int n, boolean ganjil) {
        if (n <= 0) {
            return 0;
        }
        return sukuKe(n, ganjil) + totalRekursif(n - 1, ganjil);
    }

    static int totalIteratif(int n, boolean ganjil) {
        int jumlah = 0;
        for (int i = 1; i <= n; i++) {
            jumlah += sukuKe(i, ganjil);
        }
        return jumlah;
    }

    static void cetakDeret(int n, boolean ganjil, int hasil) {
        for (int i = 1; i <= n; i++) {
            System.out.print(sukuKe(i, ganjil));
            if (i < n) {
                System.out.print("+");
            }
        }
        System.out.println("=" + hasil);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean absenGanjil = true; // Ubah ke false jika nomor absen genap

        System.out.print("Masukkan N: ");
        int n = sc.nextInt();

        int hasilRekursif = totalRekursif(n, absenGanjil);
        int hasilIteratif = totalIteratif(n, absenGanjil);

        System.out.println("Rekursif:");
        cetakDeret(n, absenGanjil, hasilRekursif);

        System.out.println("Iteratif:");
        cetakDeret(n, absenGanjil, hasilIteratif);

        System.out.println("Perbandingan: Hasil Rekursif (" + hasilRekursif + ") == Iteratif (" + hasilIteratif + ")");
        sc.close();
    }
}