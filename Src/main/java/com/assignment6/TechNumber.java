import java.util.Scanner;

public class TechNumber {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a value:");
        int n = scanner.nextInt();
        String s = String.valueOf(n);
        int half = s.length() / 2;
        long divisor = 1;
        for (int i = 0; i < half; i++) divisor *= 10;
        long sum = n / divisor + n % divisor;
        System.out.println((n >= 0 && s.length() % 2 == 0 && sum * sum == n) ? "Tech Number" : "Not a Tech Number");
    }
}
