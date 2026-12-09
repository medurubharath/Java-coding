import java.util.Scanner;

public class SmallestOfThree {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter three integers:");
        int a = scanner.nextInt(), b = scanner.nextInt(), c = scanner.nextInt();
        int smallest = a <= b ? (a <= c ? a : c) : (b <= c ? b : c);
        System.out.println(smallest);
    }
}
