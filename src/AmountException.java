// Our own error, used when an amount is zero or negative
public class AmountException extends Exception {
    public AmountException(String message) {
        super(message);
    }
}
