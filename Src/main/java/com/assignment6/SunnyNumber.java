import java.util.Scanner;

public class SunnyNumber {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a value:");
        int n = scanner.nextInt();
        long next = (long)n + 1;
        long root = (long)Math.sqrt(next);
        System.out.println((n >= 0 && root * root == next) ? "Sunny Number" : "Not a Sunny Number");
    }
}
