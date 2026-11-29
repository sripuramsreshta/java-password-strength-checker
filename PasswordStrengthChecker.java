import java.util.Scanner;

public class PasswordStrengthChecker {
    public static void main(String[] args) {
        // Read password input from the user
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the Password Strength Checker!");
        System.out.println("Enter a password:");

        // Prevent the program from crashing if no input is avaliable
        if (!scanner.hasNextLine()) {
            System.out.println("No Password input received.");
            scanner.close();
            return;
        }

        String password = scanner.nextLine();

        //Track which password requirements are met
        boolean hasLength = password.length() >= 8;
        boolean hasNumber = false;
        boolean hasSpecial = false;

        // Use one loop to check both requirements without scanning the password twice
        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);

            if (Character.isDigit(c)) {
                hasNumber = true;
            }
            //Exclude whitespace so spaces do not counts as special characters
            if (!Character.isLetterOrDigit(c) && !Character.isWhitespace(c)) {
                hasSpecial = true;
            }
        }
        // Give each requirement equal weight to keep the scoring system simple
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

    // Reuse the existing booleans so suggestions match the scoring results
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