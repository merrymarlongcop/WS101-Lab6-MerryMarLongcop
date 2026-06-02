// Exception thrown when invalid transaction data is entered
public class InvalidInputException extends Exception {

    public InvalidInputException(String message) {
        super(message);
    }
}