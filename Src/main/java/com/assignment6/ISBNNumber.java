import java.util.Scanner;

public class ISBNNumber {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a value:");
        String s = scanner.next();
        s = s.replace("-", "");
        boolean valid = s.matches("[0-9]{9}[0-9Xx]") || s.matches("[0-9]{13}");
        int sum = 0;
        if (valid) {
            for (int i = 0; i < s.length(); i++) {
                char c = s.charAt(i);
                int digit = c == 'X' || c == 'x' ? 10 : c - '0';
                sum += digit * (s.length() == 10 ? 10 - i : (i % 2 == 0 ? 1 : 3));
            }
        }
        System.out.println((valid && sum % (s.length() == 10 ? 11 : 10) == 0) ? "ISBN Number" : "Not a ISBN Number");
    }
}
