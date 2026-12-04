import java.util.Scanner;

public class Day94 {
    public static void tampilkanData(String nama, int umur, String hobi, String bacaan) {
        System.out.println("Nama: " + nama);
        System.out.println("Umur: " + umur);
        System.out.println("Hobi Anda: " + hobi);
        System.out.println("Judul Bacaan Favorit: " + bacaan);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Nama: ");
        String nama = in.nextLine();
        System.out.print("Umur: ");
        int umur = in.nextInt();
        in.nextLine();
        System.out.print("Hobi favorit: ");
        String hobi = in.nextLine();
        System.out.print("Judul karya baca fiksi favorit Anda: ");
        String bacaan = in.nextLine();
        System.out.println();

        tampilkanData(nama, umur, hobi, bacaan);
    }
}