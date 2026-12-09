import java.util.Scanner;

public class SmithNumber {
    static boolean prime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= n / i; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }
    static int digitSum(int n) {
        int sum = 0;
        while (n > 0) { sum += n % 10; n /= 10; }
        return sum;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a value:");
        int n = scanner.nextInt();
        int temp = n, sum = 0;
        for (int i = 2; i <= temp / i; i++) {
            while (temp % i == 0) {
                sum += digitSum(i);
                temp /= i;
            }
        }
        if (temp > 1) sum += digitSum(temp);
        System.out.println((n > 1 && !prime(n) && sum == digitSum(n)) ? "Smith Number" : "Not a Smith Number");
    }
}
