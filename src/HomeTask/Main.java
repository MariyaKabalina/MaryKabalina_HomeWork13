package HomeTask;

public class Main {
    public static void main(String[] args) {
        try {
            boolean result = Validator.validate("login", "password1", "password1");

        } catch (WrongLoginException | WrongPasswordException e) {
            System.out.println(e.getMessage());
        }

        try {
            boolean result = Validator.validate("login", "password", "password");

        } catch (WrongLoginException | WrongPasswordException e) {
            System.out.println(e.getMessage());
        }

        try {
            boolean result = Validator.validate("login", "password111", "password123");

        } catch (WrongLoginException | WrongPasswordException e) {
            System.out.println(e.getMessage());
        }

    }
}
