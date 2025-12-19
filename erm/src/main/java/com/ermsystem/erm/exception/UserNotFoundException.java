package com.ermsystem.erm.exception;

public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(String msg){ super(msg); }
}
