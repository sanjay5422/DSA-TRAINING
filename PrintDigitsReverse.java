import java.util.Scanner;

public class PrintDigitsReverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        if (num == 0) {
            System.out.print(0);
            return;
        }

        while (num > 0) {
            int digit = num % 10;
            System.out.print(digit + " ");
            num = num / 10;
        }
    }
}
