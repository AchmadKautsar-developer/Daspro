package Quiz_Daspro_264107020266;

import java.util.Scanner;
public class pola_01_Kautsar {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        char ulangi;
        
        do {
            System.out.print("Masukkan n (1-9): ");
            int n = input.nextInt();
            
            if (n < 1 || n > 9) {
                System.out.println("Error: n harus 1 sampai 9");
            } else {
                // Pola A: Segitiga siku-siku angka menggunakan for bersarang
                System.out.println("Pola A:");
                for (int i = 1; i <= n; i++) {
                    for (int j = 1; j <= i; j++) {
                        System.out.print(j + (j == i ? "" : " "));
                    }
                    System.out.println();
                }
                
                System.out.println("Pola B:");
                int i = 1;
                while (i <= n) {
                    int spasi = 1;
                    while (spasi <= (n - i)) {
                        System.out.print(" ");
                        spasi++;
                    }
                    
                    int bintang = 1;
                    while (bintang <= (2 * i - 1)) {
                        System.out.print("*");
                        bintang++;
                    }
                    
                    System.out.println();
                    i++;
                }
            }
            
            System.out.print("Ulangi? (y/t): ");
            ulangi = input.next().charAt(0);
            System.out.println();
            
        } while (ulangi == 'y' || ulangi == 'Y');
        
        input.close();
    }
}
