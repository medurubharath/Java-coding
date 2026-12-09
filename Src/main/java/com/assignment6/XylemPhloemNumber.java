import java.util.Scanner;

public class XylemPhloemNumber {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a value:");
        int n = scanner.nextInt();
        if (n < 10) {
            System.out.println("Enter a positive number with at least two digits");
            return;
        }
        int last = n % 10, temp = n / 10, middle = 0;
        while (temp >= 10) {
            middle += temp % 10;
            temp /= 10;
        }
        System.out.println(temp + last == middle ? "Xylem Number" : "Phloem Number");
    }
}
