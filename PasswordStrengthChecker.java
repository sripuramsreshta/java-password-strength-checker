import java.util.Scanner;

public class PasswordStrengthChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the Password Strength Checker!");
        System.out.println("Enter a password:");

        String password = scanner.nextLine();

        boolean hasLength = password.length() >= 8;

        if (hasLength) {
            System.out.println("Length requirement met.");
        } else {
            System.out.println("Length requirement not met.");
        }


        scanner.close();
    }
}