import java.util.Scanner;

public class SquareRootWithoutSqrt {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a value:");
        int n = scanner.nextInt();
        if (n < 0) { System.out.println("Invalid input"); return; }
        double low = 0, high = Math.max(1, n);
        for (int i = 0; i < 100; i++) {
            double mid = (low + high) / 2;
            if (mid * mid > n) high = mid;
            else low = mid;
        }
        System.out.printf("%.6f%n", n == 0 ? 0 : (low + high) / 2);
    }
}
