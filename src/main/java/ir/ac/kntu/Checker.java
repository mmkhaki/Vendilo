package ir.ac.kntu;

public class Checker {
    public boolean emailChecker(String email) {
        String regex = "^[a-zA-Z0-9_!#$%&'*+/=?`{|}~^.-]+@[a-zA-Z0-9.-]+$";
        return email.matches(regex);
    }

    public boolean passwordChecker(String pass) {
        String regex = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@#$%^&+=!]).{8,}$";
        return pass.matches(regex);
    }

    public boolean phoneChecker(String pass) {
        String regex = "^09\\d{9}$";
        return pass.matches(regex);
    }

}
