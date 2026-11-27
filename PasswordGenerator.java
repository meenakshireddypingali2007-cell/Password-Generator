
import java.security.SecureRandom;
import java.util.Scanner;

public class PasswordGenerator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        SecureRandom random = new SecureRandom();

        String characters =
                "ABCDEFGHIJKLMNOPQRSTUVWXYZ" +
                "abcdefghijklmnopqrstuvwxyz" +
                "0123456789" +
                "!@#$%^&*";

        System.out.println("===== PASSWORD GENERATOR =====");

        System.out.print("Enter password length: ");
        int length = sc.nextInt();

        if (length < 4 || length > 100) {
            System.out.println("Please enter a length between 4 and 100.");
        } else {

            StringBuilder password = new StringBuilder();

            for (int i = 0; i < length; i++) {
                int index = random.nextInt(characters.length());
                password.append(characters.charAt(index));
            }

            System.out.println("Generated Password: " + password);
        }

        sc.close();
    }
}
