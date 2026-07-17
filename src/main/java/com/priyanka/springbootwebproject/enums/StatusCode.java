package com.priyanka.springbootwebproject.enums;

import lombok.Data;

public enum StatusCode {

    FAILED(200),
    NOT_FOUND(404);

    private final int code;

    StatusCode(int code) {
        this.code=code;
    }

    public int getCode(){
        return code;
    }

}
