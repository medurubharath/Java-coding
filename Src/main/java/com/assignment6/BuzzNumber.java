import java.util.Scanner;

public class BuzzNumber {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a value:");
        int n = scanner.nextInt();
        
        System.out.println((n > 0 && (n % 7 == 0 || n % 10 == 7)) ? "Buzz Number" : "Not a Buzz Number");
    }
}
