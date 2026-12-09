import java.util.Scanner;

public class SumNaturalNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a value:");
        int n = scanner.nextInt();
        if (n < 0) System.out.println("Invalid input");
        else System.out.println((long)n * (n + 1L) / 2);
    }
}
