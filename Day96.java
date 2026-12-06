import java.util.Scanner;

public class Day96 {
    public static double luasPersegi(double sisi) {
        return sisi * sisi;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Masukkan panjang sisi(cm): ");
        double sisi = in.nextDouble();

        System.out.println("Luas persegi: " + luasPersegi(sisi)+"cm'2");
        in.close();
    }
}
