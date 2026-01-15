package com.manh.cp.fw.core.exception;


import java.util.ArrayList;
import java.util.List;

public enum ExceptionReason
{

    BAD_DATA("Bad data"),
    MISSING_DATA("Missing data"),
    NOT_FOUND("Not found"),
    ALLOWED_VALIDATION_ERROR("Allowed validation error"),
    UNEXPECTED_ERROR("Unexpected error"),
    FORBIDDEN("Forbidden");

    private final String reason;

    private ExceptionReason(String reason)
    {
        this.reason = reason;
    }

    public String getReason()
    {
        return this.reason;
    }

    public static List<String> getReasons()
    {
        List<String> result = new ArrayList<String>();
        for (ExceptionReason reason : values())
        {
            result.add(reason.getReason());
        }
        return result;
    }

}

