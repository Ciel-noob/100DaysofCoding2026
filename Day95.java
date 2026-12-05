import java.util.Scanner;

public class Day95 {
    public static int tambah(int angka1, int angka2) {
        return angka1 + angka2;
    }
    public static int kurang(int angka1, int angka2) {
        return angka1 - angka2;
    }
    public static int kali(int angka1, int angka2) {
        return angka1 * angka2;
    }
    public static int bagi(int angka1, int angka2) {
        return angka1 / angka2;
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Angka pertama: ");
        int angka1 = in.nextInt();
        System.out.print("Angka kedua: ");
        int angka2 = in.nextInt();

        System.out.println("Penjumlahan: " + tambah(angka1, angka2));
        System.out.println("Pengurangan: " + kurang(angka1, angka2));
        System.out.println("Perkalian: " + kali(angka1, angka2));
        if (angka2 == 0) {
            System.out.println("Pembagian: tidak dapat membagi dengan nol.");
        } else {
            System.out.println("Pembagian: " + bagi(angka1, angka2));
        }

        in.close();
    }
}
