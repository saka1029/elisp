package saka1029.elisp;

public class DecLispEOFException extends DecLispException {
    public DecLispEOFException(String format, Object... args) {
        super(format, args);
    }
}
