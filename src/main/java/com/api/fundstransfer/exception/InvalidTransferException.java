package com.api.fundstransfer.exception;

public class InvalidTransferException
        extends RuntimeException {

    public InvalidTransferException(String message) {
        super(message);
    }
}
