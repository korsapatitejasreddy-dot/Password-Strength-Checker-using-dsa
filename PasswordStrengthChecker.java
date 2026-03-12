import java.util.Scanner;

public class PasswordStrengthChecker {

    static String password = "";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n----- PASSWORD STRENGTH CHECKER -----");
            System.out.println("1. Create Password");
            System.out.println("2. Check Password Strength");
            System.out.println("3. Edit Password");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {

                case 1:
                    System.out.print("Create your password: ");
                    password = sc.nextLine();
                    System.out.println("Password created successfully!");
                    break;

                case 2:
                    if (password.equals("")) {
                        System.out.println("No password created yet!");
                    } else {
                        checkStrength(password);
                    }
                    break;

                case 3:
                    if (password.equals("")) {
                        System.out.println("No password available to edit!");
                    } else {
                        System.out.print("Enter new password: ");
                        password = sc.nextLine();
                        System.out.println("Password updated successfully!");
                    }
                    break;

                case 4:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 4);

        sc.close();
    }

    public static void checkStrength(String password) {

        int score = 0;

        if (password.length() >= 8)
            score++;

        if (password.matches(".*[A-Z].*"))
            score++;

        if (password.matches(".*[a-z].*"))
            score++;

        if (password.matches(".*[0-9].*"))
            score++;

        if (password.matches(".*[!@#$%^&*()].*"))
            score++;

        if (score <= 2)
            System.out.println("Password Strength: WEAK");
        else if (score == 3 || score == 4)
            System.out.println("Password Strength: MEDIUM");
        else
            System.out.println("Password Strength: STRONG");
    }
}