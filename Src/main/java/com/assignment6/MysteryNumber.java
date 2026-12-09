import java.util.Scanner;

public class MysteryNumber {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a value:");
        int n = scanner.nextInt();
        boolean found = false;
        for (int i = 1; i < n; i++) {
            int temp = i;
            long reverse = 0;
            while (temp > 0) {
                reverse = reverse * 10 + temp % 10;
                temp /= 10;
            }
            if (i + reverse == n) {
                System.out.println(i + " + " + reverse + " = " + n);
                found = true;
                break;
            }
        }
        System.out.println(found ? "Mystery Number" : "Not a Mystery Number");
    }
}
