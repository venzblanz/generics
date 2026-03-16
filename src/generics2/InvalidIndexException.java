package generics2;

public class InvalidIndexException extends RuntimeException {
    public InvalidIndexException() {
        super("Cannot use index on an empty array");
    }
    public InvalidIndexException(int m) {
        super("Index must be between 0 and " + m);
    }
}
