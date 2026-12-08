import java.util.Scanner;

public class Day98 {
    public static long fibonacci(int suku) {
        if (suku <= 1) {
            return suku;
        }
        return fibonacci(suku - 1) + fibonacci(suku - 2);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();

        if (n <= 0) {
            System.out.println("Angka > 0.");
        } else {
            System.out.print("Deret Fibonacci: ");
            for (int i = 0; i < n; i++) {
                if (i > 0) {
                    System.out.print(", ");
                }
                System.out.print(fibonacci(i));
            }
            System.out.println();
        }
        in.close();
    }
}