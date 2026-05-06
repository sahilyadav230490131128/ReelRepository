package com.example.EEIC.Exceptions;

public class ReelNotFoundException extends RuntimeException{

    public ReelNotFoundException()
    {
        super("Reel with this id doesn't Exists");
    }
    public ReelNotFoundException(String msg)
    {
        super(msg);
    }
}
