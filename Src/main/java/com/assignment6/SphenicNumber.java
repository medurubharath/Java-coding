import java.util.Scanner;

public class SphenicNumber {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a value:");
        int n = scanner.nextInt();
        int temp = n, count = 0;
        boolean valid = true;
        for (int i = 2; i <= temp / i; i++) {
            if (temp % i == 0) {
                temp /= i;
                count++;
                if (temp % i == 0) { valid = false; break; }
            }
        }
        if (temp > 1) count++;
        System.out.println((n > 1 && valid && count == 3) ? "Sphenic Number" : "Not a Sphenic Number");
    }
}
