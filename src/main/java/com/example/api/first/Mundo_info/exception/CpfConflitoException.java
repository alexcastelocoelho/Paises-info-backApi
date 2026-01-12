package com.example.api.first.Mundo_info.exception;

public class CpfConflitoException extends RuntimeException{

    public CpfConflitoException() {
    }

    public CpfConflitoException(String message) {
        super(message);
    }
}
