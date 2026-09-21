package com.klef.ms.sdp.exception;

public class AlreadyVotedException extends RuntimeException
{
    public AlreadyVotedException(String message)
    {
        super(message);
    }
}