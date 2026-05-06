package com.example.EEIC.Exceptions;

import com.example.EEIC.Mapper.CommentMapper;

public class CommentNotFoundException extends RuntimeException {
    public CommentNotFoundException()
    {
        super("Comment with this id didn't found, so you cant reply to it");
    }
    public CommentNotFoundException(String msg)
    {
        super(msg);
    }
}
