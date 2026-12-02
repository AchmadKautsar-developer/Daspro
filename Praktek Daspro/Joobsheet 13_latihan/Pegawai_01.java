import java.util.Scanner;

public class Pegawai_01 {
    static final int HARI = 5;

    public static int cariJamTerbanyak(int[] jamPegawai) {
        int maks = jamPegawai[0];
        for (int i = 1; i < jamPegawai.length; i++) {
            if (jamPegawai[i] > maks) {
                maks = jamPegawai[i];
            }
        }
        return maks;
    }

    public static String tentukanStatusLembur(int totalJam) {
        if (totalJam > 40) {
            return "LEMBUR";
        } else {
            return "TIDAK LEMBUR";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah pegawai: ");
        int jumlahPegawai = sc.nextInt();
        sc.nextLine();

        String[] nama = new String[jumlahPegawai];
        int[][] jamKerja = new int[jumlahPegawai][HARI];

        for (int i = 0; i < jumlahPegawai; i++) {
            System.out.print("\nNama pegawai ke-" + (i + 1) + ": ");
            nama[i] = sc.nextLine();

            for (int j = 0; j < HARI; j++) {
                while (true) {
                    System.out.print("Jam kerja hari ke-" + (j + 1) + " (0-12): ");
                    int jam = sc.nextInt();
                    if (jam >= 0 && jam <= 12) {
                        jamKerja[i][j] = jam;
                        break;
                    } else {
                        System.out.println("Jam tidak valid, ulangi!");
                    }
                }
            }
            sc.nextLine();
        }

        int[] totalPerHari = new int[HARI];
        System.out.println("\n--- Rekap per Pegawai ---");
        for (int i = 0; i < jumlahPegawai; i++) {
            int totalJam = 0;
            for (int j = 0; j < HARI; j++) {
                totalJam += jamKerja[i][j];
                totalPerHari[j] += jamKerja[i][j];
            }
            int terbanyak = cariJamTerbanyak(jamKerja[i]);
            String status = tentukanStatusLembur(totalJam);
            System.out.println(nama[i] + ": total " + totalJam + ", terbanyak " + terbanyak + ", " + status);
        }

        int hariTertinggiIdx = 0;
        for (int j = 1; j < HARI; j++) {
            if (totalPerHari[j] > totalPerHari[hariTertinggiIdx]) {
                hariTertinggiIdx = j;
            }
        }

        System.out.println("\n--- Total Jam Kerja per Hari ---");
        for (int j = 0; j < HARI; j++) {
            System.out.println("Hari ke-" + (j + 1) + ": " + totalPerHari[j]);
        }
        System.out.println("Hari dengan total jam kerja tertinggi: Hari ke-" + (hariTertinggiIdx + 1));

        sc.close();
    }
}