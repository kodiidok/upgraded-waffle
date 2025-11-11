package com.digital.typeb.upgraded_waffle.model;

public class ResponseError {
    private final String error;

    public ResponseError(String error) {
        this.error = error;
    }

    public String getError() {
        return error;
    }
}
