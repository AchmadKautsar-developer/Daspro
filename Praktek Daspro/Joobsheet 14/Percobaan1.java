public class Percobaan1 {
    static int faktorialRekursif(int n) {
        if (n == 0) {
            return 1;
        } else {
            return n * faktorialRekursif(n - 1);
        }
    }

    static int faktorialIteratif(int n) {
        int faktor = 1;
        for (int i = n; i >= 1; i--) {
            faktor = faktor * i;
        }
        return faktor;
    }

    public static void main(String[] args) {
        System.out.println("n = 0 -> Rekursif: " + faktorialRekursif(0) + ", Iteratif: " + faktorialIteratif(0));
        System.out.println("n = 1 -> Rekursif: " + faktorialRekursif(1) + ", Iteratif: " + faktorialIteratif(1));
        System.out.println("n = 5 -> Rekursif: " + faktorialRekursif(5) + ", Iteratif: " + faktorialIteratif(5));
    }
}