package sit707_week6;

public class PasswordValidator {

    public static boolean isValidPassword(String password) {

        if (password == null) {
            return false;
        }

        if (password.isEmpty()) {
            return false;
        }

        if (password.length() < 8) {
            return false;
        }

        if (password.contains(" ")) {
            return false;
        }

        boolean hasUppercase = false;
        boolean hasLowercase = false;
        boolean hasDigit = false;
        boolean hasSpecialCharacter = false;

        for (int i = 0; i < password.length(); i++) {
            char currentCharacter = password.charAt(i);

            if (Character.isUpperCase(currentCharacter)) {
                hasUppercase = true;
            } else if (Character.isLowerCase(currentCharacter)) {
                hasLowercase = true;
            } else if (Character.isDigit(currentCharacter)) {
                hasDigit = true;
            } else {
                hasSpecialCharacter = true;
            }
        }

        return hasUppercase && hasLowercase && hasDigit && hasSpecialCharacter;
    }
}