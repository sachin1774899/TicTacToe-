package Projects.TicTacToe.Exception;

public class invalidSymbol extends RuntimeException {
    protected invalidSymbol(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }

    public invalidSymbol(Throwable cause) {
        super(cause);
    }

    public invalidSymbol(String message, Throwable cause) {
        super(message, cause);
    }

    public invalidSymbol() {
        super();
    }

    public invalidSymbol(String message) {
        super(message);
    }
}
