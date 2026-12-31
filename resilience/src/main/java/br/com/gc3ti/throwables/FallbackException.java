package br.com.gc3ti.throwables;

public class FallbackException extends RuntimeException {
    public FallbackException(String message, Throwable cause) {
        super(message, cause);
    }
}
