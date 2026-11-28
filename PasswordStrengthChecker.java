import java.util.Scanner;

public class PasswordStrengthChecker {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the Password Strength Checker!");
        System.out.println("Enter a password: ");

        String password = scanner.nextLine();

        System.out.println("Password received.");

        scanner.close();
    }
}

