package UAS_DASPRO_264107020266;
import java.util.Scanner;

public class array1d_01_Kautsar {
public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan banyak data (1-10): ");
        int n = sc.nextInt();

        if (n < 1 || n > 10) {
            System.out.println("Error: banyak data harus 1 sampai 10");
            sc.close();
            return;
        }

        int[] data = new int[n];
        int total = 0;

        for (int i = 0; i < n; i++) {
            System.out.print("Data ke-" + (i + 1) + ": ");
            data[i] = sc.nextInt();
            total += data[i];
        }

        int tertinggi = data[0];
        int idxTertinggi = 0;
        int terendah = data[0];
        int idxTerendah = 0;

        for (int i = 1; i < n; i++) {
            if (data[i] > tertinggi) {
                tertinggi = data[i];
                idxTertinggi = i;
            }
            if (data[i] < terendah) {
                terendah = data[i];
                idxTerendah = i;
            }
        }

        double rataRata = (double) total / n;

        System.out.print("Data           : ");
        for (int i = 0; i < n; i++) {
            System.out.print(data[i] + (i < n - 1 ? " " : ""));
        }
        System.out.println();
        System.out.println("Rata-rata      : " + rataRata);
        System.out.println("Nilai tertinggi: " + tertinggi + " (indeks " + idxTertinggi + ")");
        System.out.println("Nilai terendah : " + terendah + " (indeks " + idxTerendah + ")");

        sc.close();
    }    
}
