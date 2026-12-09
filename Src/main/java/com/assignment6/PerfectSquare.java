import java.util.Scanner;

public class PerfectSquare {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a value:");
        int n = scanner.nextInt();
        long root = (long)Math.sqrt(n);
        System.out.println((n >= 0 && root * root == n) ? "PerfectSquare" : "Not a PerfectSquare");
    }
}
