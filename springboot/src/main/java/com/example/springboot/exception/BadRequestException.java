package com.example.springboot.exception;

public class BadRequestException extends RuntimeException {

    public BadRequestException(String msg) { super(msg); }
}
