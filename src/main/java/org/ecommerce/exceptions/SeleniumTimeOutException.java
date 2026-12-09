package org.ecommerce.exceptions;

public class SeleniumTimeOutException extends RuntimeException {
    public SeleniumTimeOutException(String message) {
        super(message);
    }
}
