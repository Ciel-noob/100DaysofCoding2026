import java.util.Scanner;

public class Day99 {

    public static boolean prima(int n) {
        if (n < 2) {
            return false;
        }
        for (int i = 2; i <= n / i; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan Angka n: ");
        int n = in.nextInt();

        System.out.print("Deretan bilangan prima 1-" + n + ": ");
        for (int i = 1; i <= n; i++) {
            if (prima(i)) {
                System.out.print(i + " ");
            }
        }
        System.out.println();






































































        System.out.println("Last Day Commit loh ya :)))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))");
        in.close();
    }
}