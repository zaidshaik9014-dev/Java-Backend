package com.zaid.crudSpringBootDemo.dto;

import java.time.LocalDateTime;

public class ExceptionResponseDto {

    public ExceptionResponseDto() {
    }

    public ExceptionResponseDto(LocalDateTime timestamp, int statusCode, String error, String msg, String path) {
        this.timestamp = timestamp;
        this.statusCode = statusCode;
        this.error = error;
        this.msg = msg;
        this.path = path;
    }
    
    private LocalDateTime timestamp;
    private int statusCode;
    private String error;
    private String msg;
    private String path;

    public LocalDateTime getTimesstamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(int statusCode) {
        this.statusCode = statusCode;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }
}
