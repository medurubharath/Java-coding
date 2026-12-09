import java.util.Scanner;

public class GCD {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter two integers:");
        int a = scanner.nextInt(), b = scanner.nextInt();
        long x = Math.abs((long)a), y = Math.abs((long)b);
        while (y != 0) {
            long temp = y;
            y = x % y;
            x = temp;
        }
        System.out.println(x);
    }
}
