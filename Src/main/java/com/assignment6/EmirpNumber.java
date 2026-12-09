import java.util.Scanner;

public class EmirpNumber {
    static boolean prime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= n / i; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a value:");
        int n = scanner.nextInt();
        int temp = n;
        long reverse = 0;
        while (temp > 0) {
            reverse = reverse * 10 + temp % 10;
            temp /= 10;
        }
        System.out.println((prime(n) && reverse != n && reverse <= Integer.MAX_VALUE && prime((int)reverse)) ? "Emirp Number" : "Not a Emirp Number");
    }
}
