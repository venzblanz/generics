package generics;

public class InvalidIndexException extends RuntimeException {
    public InvalidIndexException(int m) {
        super("Index must be between 0 and " + m);
    }
    public InvalidIndexException() {
        super("Cannot use index on an empty array");
    }
}
