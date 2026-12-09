import java.util.Scanner;

public class KrishnamurthyNumber {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a value:");
        int n = scanner.nextInt();
        int temp = n, sum = 0;
        while (temp > 0) {
            int digit = temp % 10, fact = 1;
            for (int i = 1; i <= digit; i++) fact *= i;
            sum += fact;
            temp /= 10;
        }
        System.out.println((n > 0 && sum == n) ? "Krishnamurthy Number" : "Not a Krishnamurthy Number");
    }
}
