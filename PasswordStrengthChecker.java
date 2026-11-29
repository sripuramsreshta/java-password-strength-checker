import java.util.Scanner;

public class PasswordStrengthChecker {
    public static void main(String[] args) {
        // Read password input from the user
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the Password Strength Checker!");
        System.out.println("Enter a password:");

        String password = scanner.nextLine();

        //Track which password requirements are met
        boolean hasLength = password.length() >= 8;
        boolean hasNumber = false;
        boolean hasSpecial = false;

        //Check for numbers and special characters in a single loop
        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);

            if (Character.isDigit(c)) {
                hasNumber = true;
            }
            //Exclude spaces from the special character check
            if (!Character.isLetterOrDigit(c) && !Character.isWhitespace(c)) {
                hasSpecial = true;
            }
        }
        // Award one point for each requirement that is met
        int score = 0;

        if (hasLength) {
            System.out.println("Length requirement met.");
            score++;
        } else {
            System.out.println("Length requirement not met.");
        }

        if (hasNumber) {
            System.out.println("Number requirement met.");
            score++;
        } else {
            System.out.println("Number requirement not met.");
        }

        if (hasSpecial) {
            System.out.println("Special character requirement met.");
            score++;
        } else {
            System.out.println("Special character requirement not met.");
        }
        // Determine password strength based on the total score
        if (score == 3) {
            System.out.println("Password strength: Strong");
        } else if (score == 2) {
            System.out.println("Password strength: Medium");
        } else {
            System.out.println("Password strength: Weak");
        }

    //Provide suggestions based on missing requirements
System.out.println("\nSuggestions:");

if (score == 3) {
    System.out.println("Your password meets all three requirements.");
} else {
    if (!hasLength) {
        System.out.println("- Use at least 8 characters.");
    }

    if (!hasNumber) {
        System.out.println("- Add at least one number.");
    }

    if (!hasSpecial) {
        System.out.println("- Add at least one special character.");
    }
}

        scanner.close();
    }
}