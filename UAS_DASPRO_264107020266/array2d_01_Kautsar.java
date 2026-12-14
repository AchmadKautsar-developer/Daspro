package UAS_DASPRO_264107020266;
import java.util.Scanner;

public class array2d_01_Kautsar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

  System.out.print("Masukkan jumlah baris (1-5): ");
        int b = sc.nextInt();
        System.out.print("Masukkan jumlah kolom (1-5): ");
        int k = sc.nextInt();

        if (b < 1 || b > 5 || k < 1 || k > 5) {
            System.out.println("Error: ukuran matriks harus 1 sampai 5");
            sc.close();
            return;
        }

        int[][] matriks = new int[b][k];

        for (int i = 0; i < b; i++) {
            for (int j = 0; j < k; j++) {
                matriks[i][j] = sc.nextInt();
            }
        }

        int terbesar = matriks[0][0];

        System.out.println("Matriks:");
        for (int i = 0; i < b; i++) {
            for (int j = 0; j < k; j++) {
                System.out.print(matriks[i][j] + (j < k - 1 ? " " : ""));
                if (matriks[i][j] > terbesar) {
                    terbesar = matriks[i][j];
                }
            }
            System.out.println();
        }

        for (int i = 0; i < b; i++) {
            int jumlahBaris = 0;
            for (int j = 0; j < k; j++) {
                jumlahBaris += matriks[i][j];
            }
            System.out.println("Jumlah baris " + (i + 1) + ": " + jumlahBaris);
        }

        for (int j = 0; j < k; j++) {
            int jumlahKolom = 0;
            for (int i = 0; i < b; i++) {
                jumlahKolom += matriks[i][j];
            }
            System.out.println("Jumlah kolom " + (j + 1) + ": " + jumlahKolom);
        }

        System.out.println("Elemen terbesar: " + terbesar);

        sc.close();
    }
}
