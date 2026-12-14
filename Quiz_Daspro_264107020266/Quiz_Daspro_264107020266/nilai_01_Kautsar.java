package Quiz_Daspro_264107020266;

import java.util.Scanner;
public class nilai_01_Kautsar {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        int banyakData = 0;
        double totalNilai = 0;
        int nilaiMax = 0;  
        int nilaiMin = 100; 
        int jumlahLulus = 0;
        
        int nilai;
        while (true) {
            System.out.print("Nilai: ");
            nilai = input.nextInt();
            
            if (nilai == -1) {
                break;
            }
            
            if (nilai < 0 || nilai > 100) {
                System.out.println("Error: nilai harus 0 sampai 100");
                continue;
            }
            
            if (banyakData == 0) {
                nilaiMax = nilai;
                nilaiMin = nilai;
            } else {
                if (nilai > nilaiMax) {
                    nilaiMax = nilai;
                }
                if (nilai < nilaiMin) {
                    nilaiMin = nilai;
                }
            }
            
            banyakData++;
            totalNilai += nilai;
            
            if (nilai >= 60) {
                jumlahLulus++;
            }
        }
        
        System.out.println("===== REKAP NILAI =====");
        if (banyakData == 0) {
            System.out.println("Tidak ada data nilai yang valid");
        } else {
            double rataRata = totalNilai / banyakData;
            System.out.println("Banyak data: " + banyakData);
            System.out.println("Rata-rata : " + rataRata);
            System.out.println("Nilai max : " + nilaiMax);
            System.out.println("Nilai min : " + nilaiMin);
            System.out.println("Jumlah lulus: " + jumlahLulus);
        }
        
        input.close();
    } 
}
