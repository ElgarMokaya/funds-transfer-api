package com.api.fundstransfer.exception;

public class InsufficientBalanceException extends  RuntimeException {
    public InsufficientBalanceException(String message){
        super(message);
    }
}
