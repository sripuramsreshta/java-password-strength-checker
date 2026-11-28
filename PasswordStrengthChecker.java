import java.util.Scanner;

public class PasswordStrengthChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.println("Welcome to the Password Strength Checker!");
        System.out.println("Enter a password:");

        String password = scanner.nextLine();

        boolean hasLength = password.length() >= 8;
        boolean hasNumber = false;
        boolean hasSpecial = false;



        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);

            if (Character.isDigit(c)) {
                hasNumber = true;
            }

            if (!Character.isLetterOrDigit(c) && !Character.isWhitespace(c)) {
                hasSpecial = true;
            }





        }

        if (hasLength) {
            System.out.println("Length requirement met.");
        } else {
            System.out.println("Length requirement not met.");
        }




        if (hasNumber) {
            System.out.println("Number requirement met.");
        } else {
            System.out.println("Number requirement not met.");
        }



        if (hasSpecial) {
            System.out.println("Special character requirement met.");
        } else {
            System.out.println("Special character requirement not met.");
        }

        scanner.close();
    }





    
}