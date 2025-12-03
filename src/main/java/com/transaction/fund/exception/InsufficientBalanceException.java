package com.transaction.fund.exception;

public class InsufficientBalanceException extends RuntimeException{

    public InsufficientBalanceException(String message)
    {
        super(message);
    }
}
