package HomeTask;

public class Validator {
    public static boolean validate (String login, String password, String confirmPassword)
        throws WrongLoginException, WrongPasswordException {
        if (login.length() >= 20 || login.contains(" ")) {
            throw new WrongLoginException("Некорректный логин: проеврьте длину (должна быть не меньше 20 символов), БЕЗ пробелов");
        }

        if (password.length() >= 20 || password.contains(" ") || !password.matches(".*\\d.*")) {
            throw new WrongPasswordException("Некорректный пароль: проеврьте длину (должна быть не меньше 20 символов), БЕЗ пробелов и содержать хотя бы одну цифру");

        }

        if (!password.equals(confirmPassword)) {
            throw new WrongPasswordException("Пароли не совпадают");
        }

        return true;
    }
}
