import java.util.Locale;
import java.util.Scanner;

public class Tugas2DiskonRekursif {
    static double hitungHargaTahap(double hargaAwal, int tahap) {
        if (tahap == 0) {
            return hargaAwal;
        }
        double hargaSebelumnya = hitungHargaTahap(hargaAwal, tahap - 1);
        double hargaSekarang = hargaSebelumnya * 0.90; // Diskon 10% dari harga sebelumnya
        System.out.printf(Locale.forLanguageTag("id-ID"),
                "Harga setelah diskon tahap %d: Rp%.2f%n", tahap, hargaSekarang);
        return hargaSekarang;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan harga awal: ");
        double hargaAwal = sc.nextDouble();
        System.out.print("Masukkan jumlah tahapan diskon: ");
        int jumlahTahap = sc.nextInt();

        double hargaAkhir = hitungHargaTahap(hargaAwal, jumlahTahap);
        System.out.printf(Locale.forLanguageTag("id-ID"),
                "Harga akhir: Rp%.2f%n", hargaAkhir);

        sc.close();
    }
}
