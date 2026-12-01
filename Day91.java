import java.util.Scanner;

public class Day91 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Masukkan angka: ");
        int a = in.nextInt();
        long hasil = faktorial(a);
        System.out.println("Faktorial " + a + ": " + hasil);
    }
    public static long faktorial(int a) {
        long hasil = 1;
        for (int i = 1; i <= a; i++) {
            hasil *= i;
        }
        return hasil;
    }
}