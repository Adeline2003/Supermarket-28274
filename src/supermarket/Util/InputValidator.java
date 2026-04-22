package supermarket.Util;

public class InputValidator {
    public static boolean isEmpty(String input) {
        return input == null || input.trim().isEmpty();
    }

    public static boolean isPositiveNumber(double num) {
        return num > 0;
    }

    public static boolean isValidPhone(String phone) {
        return phone.matches("\\d{10}");
    }

    public static void error(String msg) {
        System.out.println("Error: " + msg);
    }
}
