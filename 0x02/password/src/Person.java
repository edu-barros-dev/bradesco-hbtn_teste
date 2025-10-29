public class Person {

    public boolean checkUser(String username) {
        return username.length() >= 8 && username.matches("[a-zA-Z0-9 ]*");
    }

    public boolean checkPassword(String password) {
        return password.length() >= 8 &&
               password.matches(".*[A-Z].*") &&
//               password.matches(".*[a-z].*") &&
               password.matches(".*[0-9].*") &&
               password.matches(".*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>\\/?].*");
    }

}
