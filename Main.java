import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your password: ");
        String password = scanner.nextLine();
        int length = password.length();
        if (length <= 4) {
            System.out.println("Password must be at least 4.");
            return;
        }

        boolean hasDigit = false;
        boolean hasLetter = false;
        boolean hasUpper = false;
        boolean hasSpecial = false;

        for (char c : password.toCharArray()) {
            if (Character.isDigit(c)) hasDigit = true;
            if (Character.isLetter(c)) hasLetter = true;
            if (Character.isUpperCase(c)) hasUpper = true;
            if (!Character.isLetterOrDigit(c)) hasSpecial = true;
        }

        if (hasLetter && !hasDigit && !hasUpper && !hasSpecial) {
            System.out.println("Your password is very easy!");
        } else if (hasLetter && hasDigit && hasUpper && !hasSpecial) {
            System.out.println("Your password is medium difficulty!");
        } else if (hasLetter && hasDigit && hasUpper && hasSpecial) {
            System.out.println("Your password is very strong!");
        } else {
            System.out.println("Your password is of unknown difficulty.");
        }
        scanner.close();
       // int numbers = 123456789;
        // String upperLetters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        // String smallLetters = "abcdefghijklmnopqrstuvwxyz";
        // String specialLetters = "!@#$%^&*()";
    }
}
