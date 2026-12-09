import java.util.Scanner;

public class NeonNumber {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a value:");
        int n = scanner.nextInt();
        long square = (long)n * n;
        int sum = 0;
        while (square > 0) {
            sum += square % 10;
            square /= 10;
        }
        System.out.println((n >= 0 && sum == n) ? "Neon Number" : "Not a Neon Number");
    }
}
