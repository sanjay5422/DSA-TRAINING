import java.util.Scanner;

public class SplitPhoneNumber {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String phone = sc.nextLine().trim();

        // Normalize: remove any non-digit characters
        String digits = phone.replaceAll("\\D", "");

        if (digits.length() == 10) {
            String area = digits.substring(0, 3);
            String exch = digits.substring(3, 6);
            String number = digits.substring(6);

            System.out.println("Area Code : " + area);
            System.out.println("Exchange  : " + exch);
            System.out.println("Number    : " + number);
        } else if (phone.contains("-")) {
            String[] parts = phone.split("-");
            if (parts.length == 3) {
                System.out.println("Area Code : " + parts[0]);
                System.out.println("Exchange  : " + parts[1]);
                System.out.println("Number    : " + parts[2]);
            } else {
                System.out.println("Invalid phone format");
            }
        } else {
            System.out.println("Invalid phone format");
        }
    }
}
