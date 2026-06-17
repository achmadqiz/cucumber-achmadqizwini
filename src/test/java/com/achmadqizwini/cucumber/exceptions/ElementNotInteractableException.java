package com.achmadqizwini.cucumber.exceptions;

public class ElementNotInteractableException extends RuntimeException {

    public ElementNotInteractableException(String message) {
        super(message);
    }
    public ElementNotInteractableException(String message, Throwable cause) {
        super(message, cause);
    }
}
