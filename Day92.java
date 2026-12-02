import java.util.Scanner;

public class Day92 {
    public static double angka(double a){
        Scanner in = new Scanner(System.in);
        System.out.print("Masukkan Angka Pecahan: ");
        return a = in.nextInt();
    }
    public static void main(String[] args) {
        System.out.println("Ceil: "+Math.ceil(angka(0)));  
        System.out.println("Floor: "+Math.floor(angka(0)));  
        System.out.println("Round: "+Math.round(angka(0)));  
    }
}
