import java.util.Scanner;

public class FascinatingNumber {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a value:");
        int n = scanner.nextInt();
        String s = "" + n + (2L * n) + (3L * n);
        boolean valid = s.length() == 9;
        for (char c = '1'; c <= '9'; c++) {
            if (s.indexOf(c) < 0) valid = false;
        }
        System.out.println((n >= 100 && valid) ? "Fascinating Number" : "Not a Fascinating Number");
    }
}
