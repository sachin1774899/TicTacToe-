package Projects.TicTacToe.Exception;

public class InvalidPlayer extends RuntimeException {
    public InvalidPlayer(String message) {
        super(message);
    }

    public InvalidPlayer(String message, Throwable cause) {
        super(message, cause);
    }

    public InvalidPlayer(Throwable cause) {
        super(cause);
    }

    public InvalidPlayer(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }

    public InvalidPlayer() {
    }
}
