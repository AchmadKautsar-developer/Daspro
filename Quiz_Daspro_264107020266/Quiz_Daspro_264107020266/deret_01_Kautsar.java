package Quiz_Daspro_264107020266;

import java.util.Scanner;
public class deret_01_Kautsar {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukkan n: ");
        int n = input.nextInt();
        
        if (n <= 0) {
            System.out.println("Error: n harus lebih dari 0");
        } else {
            System.out.print("Deret: ");
            int jumlahGenap = 0;
            int jumlahGanjil = 0;
            int jumlahKelipatan3 = 0;
            
            for (int i = 1; i <= n; i++) {
                System.out.print(i);
                
                if (i % 2 == 0) {
                    jumlahGenap += i;
                } else {
                    jumlahGanjil += i;
                }
                
                if (i % 3 == 0) {
                    jumlahKelipatan3 += i;
                }
            }
            
            System.out.println();
            System.out.println("Jumlah genap: " + jumlahGenap);
            System.out.println("Jumlah ganjil: " + jumlahGanjil);
            System.out.println("Jumlah kelipatan 3: " + jumlahKelipatan3);
        }
        input.close();
    }
}
