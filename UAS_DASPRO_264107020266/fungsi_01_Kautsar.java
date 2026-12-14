package UAS_DASPRO_264107020266;
import java.util.Scanner;

public class fungsi_01_Kautsar {
    public static boolean nilaiValid(double nilai) {
        return nilai >= 0 && nilai <= 100;
    }

    public static double hitungNilaiAkhir(double nilaiTugas, double nilaiUTS, double nilaiUAS) {
        return (nilaiTugas * 0.3) + (nilaiUTS * 0.3) + (nilaiUAS * 0.4);
    }

    public static String tentukanGrade(double nilaiAkhir) {
        if (nilaiAkhir >= 80) {
            return "A";
        } else if (nilaiAkhir >= 70) {
            return "B";
        } else if (nilaiAkhir >= 60) {
            return "C";
        } else {
            return "D";
        }
    }

    public static void cetakHasil(String nama, double nilaiAkhir, char grade) {
        System.out.println("===== NILAI AKHIR MAHASISWA =====");
        System.out.println("Nama Mahasiswa: " + nama);
        System.out.println("Nilai Akhir   : " + nilaiAkhir);
        System.out.println("Grade         : " + grade);
    }
     
    public static void main(String[]args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan nama mahasiswa: ");
        String nama = sc.nextLine();
        System.out.print("Tugas: ");
        double nilaiTugas = sc.nextDouble();
        System.out.print("UTS: ");
        double nilaiUTS = sc.nextDouble();
        System.out.print("UAS: ");
        double nilaiUAS = sc.nextDouble();

        if (!nilaiValid(nilaiTugas) || !nilaiValid(nilaiUTS) || !nilaiValid(nilaiUAS)) {
            System.out.println("Error: Nilai harus antara 0 dan 100.");
        } else {
            double nilaiAkhir = hitungNilaiAkhir(nilaiTugas, nilaiUTS, nilaiUAS);
            String grade = tentukanGrade(nilaiAkhir);
            cetakHasil(nama, nilaiAkhir, grade.charAt(0));
        }
        sc.close();
    }
}
