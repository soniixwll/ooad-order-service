package ua.edu.ucu.apps.orders.payment;

/** CreditCard payment strategy. */
public class CreditCardPaymentStrategy implements Payment {
    private final boolean valid;
    private double charged;

    public CreditCardPaymentStrategy(String cardNumber) {
        valid = isValid(cardNumber);
    }

    @Override
    public boolean pay(double amount) {
        if (!valid || !Double.isFinite(amount) || amount <= 0) {
            return false;
        }
        charged += amount;
        return true;
    }

    public double getCharged() {
        return charged;
    }

    private static boolean isValid(String cardNumber) {
        if (cardNumber == null) {
            return false;
        }
        String digits = cardNumber.replace(" ", "");
        if (!digits.matches("[0-9]{16}")) {
            return false;
        }
        int sum = 0;
        for (int i = 0; i < digits.length(); i++) {
            int digit = digits.charAt(i) - '0';
            if (i % 2 == 0) {
                digit *= 2;
                if (digit > 9) {
                    digit -= 9;
                }
            }
            sum += digit;
        }
        return sum % 10 == 0;
    }
}
