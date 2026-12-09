import java.util.Scanner;

public class SpyNumber {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a value:");
        int n = scanner.nextInt();
        int temp = n, sum = 0, product = 1;
        do {
            int digit = temp % 10;
            sum += digit;
            product *= digit;
            temp /= 10;
        } while (temp > 0);
        System.out.println((n >= 0 && sum == product) ? "Spy Number" : "Not a Spy Number");
    }
}
