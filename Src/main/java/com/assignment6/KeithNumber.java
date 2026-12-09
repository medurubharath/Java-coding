import java.util.Scanner;

public class KeithNumber {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a value:");
        int n = scanner.nextInt();
        String s = String.valueOf(n);
        int k = s.length();
        long[] terms = new long[k];
        for (int i = 0; i < k; i++) terms[i] = s.charAt(i) - '0';
        long sum = 0;
        if (n >= 10) {
            while (sum < n) {
                sum = 0;
                for (int i = 0; i < k; i++) sum += terms[i];
                for (int i = 0; i < k - 1; i++) terms[i] = terms[i + 1];
                terms[k - 1] = sum;
            }
        }
        System.out.println((n >= 10 && sum == n) ? "Keith Number" : "Not a Keith Number");
    }
}
