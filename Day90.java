import java.util.Scanner;

public class Day90 {
    public static void main(String[] args) {
       Scanner in = new Scanner(System.in);
       int p = in.nextInt();
       int l = in.nextInt();
       double luas = hitungLuasPersegiPanjang(p, l);

        System.out.println("Panjang: " + p);
        System.out.println("Lebar: " + l);
        System.out.println("Luas persegi panjang: " + luas);
    }

    private static double hitungLuasPersegiPanjang(double p, double l) {
        return p * l;
    }
}
