import java.util.Scanner;

public class Day93 {
    public static void garis() {
        System.out.println("=======================");
    }

    public static void data() {
       Scanner in = new Scanner(System.in);
       System.out.print("Nama: ");
       String n = in.nextLine();
       System.out.print("Umur: ");
       int u = in.nextInt();
       in.nextLine();
       System.out.print("Hobi Fav: ");
       String h = in.nextLine();
       System.out.print("Judul Karya Baca Fiksi Fav Anda: ");
       String b = in.nextLine();

       System.out.println();
       System.out.println("Nama: " + n);
       System.out.println("Umur: " + u);
       System.out.println("Hobi Anda: " + h);
       System.out.println("Judul Bacaan Fav: "+b);
    }

    public static void main(String[] args) {
        garis();
        data();
    }
}
