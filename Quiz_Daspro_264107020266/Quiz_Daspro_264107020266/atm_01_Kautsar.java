package Quiz_Daspro_264107020266;

import java.util.Scanner;
public class atm_01_Kautsar {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int saldo = 1000000;
        int pilihan;
        
        do {
            System.out.println("===== MENU ATM =====");
            System.out.println("1. Cek Saldo");
            System.out.println("2. Setor Tunai");
            System.out.println("3. Tarik Tunai");
            System.out.println("4. Keluar");
            System.out.print("Pilihan: ");
            pilihan = input.nextInt();
            
            switch (pilihan) {
                case 1:
                    String formatSaldo1 = String.format("%,d", saldo).replace(',', '.');
                    System.out.println("Saldo Anda: Rp " + formatSaldo1);
                    break;
                case 2:
                    System.out.print("Masukkan nominal setor: ");
                    int setor = input.nextInt();
                    if (setor <= 0) {
                        System.out.println("Error: nominal tidak valid");
                    } else {
                        saldo += setor;
                        String formatSaldo2 = String.format("%,d", saldo).replace(',', '.');
                        System.out.println("Setor berhasil. Saldo: Rp " + formatSaldo2);
                    }
                    break;
                case 3:
                    System.out.print("Masukkan nominal tarik: ");
                    int tarik = input.nextInt();
                    if (tarik <= 0) {
                        System.out.println("Error: nominal tidak valid");
                    } else if (tarik > saldo) {
                        System.out.println("Error: saldo tidak cukup");
                    } else {
                        saldo -= tarik;
                        String formatSaldo3 = String.format("%,d", saldo).replace(',', '.');
                        System.out.println("Tarik berhasil. Saldo: Rp " + formatSaldo3);
                    }
                    break;
                case 4:
                    System.out.println("Terima kasih. Program selesai.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid");
                    break;
            }
            System.out.println();
        } while (pilihan != 4);
        
        input.close();
    }
}
