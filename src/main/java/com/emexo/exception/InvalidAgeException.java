package com.emexo.exception;

public class InvalidAgeException extends Exception {

    public InvalidAgeException(){
        super();
    }

    public InvalidAgeException(String msg){
        super(msg);
    }

    public InvalidAgeException(String msg, Throwable t){
        super(msg, t);
    }
}
