package com.video2.identity.exception;

public enum ErrorCode {
    INVALID_KEY(9999,"Invalid Message key"),
    UNCATEGORIZED_EXISTED(2004,"Uncategorized error"),
    USER_EXISTED(2005,"User existed"),
    USERNAME_INVALID(2006,"Username must be at least 3 character"),
    PASSWORD_INVALID(2007,"Password must be at least 8 character"),
    USER_NOT_EXISTED(2222,"User not existed")
    ;
    private int code;
    private String message;

    ErrorCode(int code, String message) {
        this.code = code;
        this.message = message;
    }

    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}
