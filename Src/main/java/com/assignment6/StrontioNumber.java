import java.util.Scanner;

public class StrontioNumber {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a value:");
        int n = scanner.nextInt();
        long value = n * 2L;
        System.out.println((n >= 1000 && n <= 9999 && value / 10 % 10 == value / 100 % 10) ? "Strontio Number" : "Not a Strontio Number");
    }
}
