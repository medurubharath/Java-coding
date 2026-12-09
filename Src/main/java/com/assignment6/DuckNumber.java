import java.util.Scanner;

public class DuckNumber {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a value:");
        String s = scanner.next();
        
        System.out.println((s.matches("[1-9][0-9]*") && s.indexOf('0') >= 0) ? "Duck Number" : "Not a Duck Number");
    }
}
