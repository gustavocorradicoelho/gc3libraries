package br.com.gc3ti.throwables;


import lombok.Getter;

public class NumberConversionException extends RuntimeException {

    @Getter
    private final Number number;

    public NumberConversionException(Number number) {
        super();
        this.number = number;
    }

    public NumberConversionException(String message, Number number) {
        super(message);
        this.number = number;
    }

    public NumberConversionException(String message, Throwable cause, Number number) {
        super(message, cause);
        this.number = number;
    }
}
