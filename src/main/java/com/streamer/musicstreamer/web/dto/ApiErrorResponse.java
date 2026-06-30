package com.streamer.musicstreamer.web.dto;

public class ApiErrorResponse {
    private String error;
    private String detail;

    public ApiErrorResponse() {
    }

    public ApiErrorResponse(String error, String detail) {
        this.error = error;
        this.detail = detail;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public String getDetail() {
        return detail;
    }

    public void setDetail(String detail) {
        this.detail = detail;
    }
}
