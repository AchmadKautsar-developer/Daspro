import java.util.Scanner;

public class NilaiMhs_01 {
    static final int JUMLAH_TUGAS = 5;

    public static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        return (0.35 * kuis) + (0.15 * uts) + (0.30 * uas) + (0.20 * rataTugas);
    }

    public static String tentukanStatus(double na) {
        if (na > 50) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int jumlahMahasiswa = 0;
        int jumlahLulus = 0;
        int jumlahTidakLulus = 0;
        String tambah;

        do {
            System.out.print("\nNama mahasiswa: ");
            String nama = sc.nextLine();

            System.out.print("Nilai Kuis    : ");
            double kuis = sc.nextDouble();

            System.out.print("Nilai UTS     : ");
            double uts = sc.nextDouble();

            System.out.print("Nilai UAS     : ");
            double uas = sc.nextDouble();

            double totalTugas = 0;
            for (int i = 0; i < JUMLAH_TUGAS; i++) {
                while (true) {
                    System.out.print("Nilai Tugas ke-" + (i + 1) + " (0-100): ");
                    double nilaiTugas = sc.nextDouble();
                    if (nilaiTugas >= 0 && nilaiTugas <= 100) {
                        totalTugas += nilaiTugas;
                        break;
                    } else {
                        System.out.println("Nilai tugas tidak valid (0-100), ulangi!");
                    }
                }
            }
            sc.nextLine();

            double rataTugas = totalTugas / JUMLAH_TUGAS;
            double na = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            String status = tentukanStatus(na);

            jumlahMahasiswa++;
            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }

            System.out.printf("Nama: %s | NA: %.2f | Status: %s%n", nama, na, status);

            System.out.print("Tambah mahasiswa? (y/t): ");
            tambah = sc.nextLine();
        } while (tambah.equalsIgnoreCase("y"));

        System.out.println("\n--- Rekap Akhir ---");
        System.out.println("Jumlah mahasiswa   : " + jumlahMahasiswa);
        System.out.println("Jumlah lulus       : " + jumlahLulus);
        System.out.println("Jumlah tidak lulus : " + jumlahTidakLulus);

        sc.close();
    }
}