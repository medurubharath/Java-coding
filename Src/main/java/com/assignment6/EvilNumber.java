import java.util.Scanner;

public class EvilNumber {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a value:");
        int n = scanner.nextInt();
        int temp = n, count = 0;
        while (temp > 0) {
            count += temp % 2;
            temp /= 2;
        }
        System.out.println((n >= 0 && count % 2 == 0) ? "Evil Number" : "Not a Evil Number");
    }
}
