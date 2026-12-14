package com.logpulse.model;

public class ErrorLog extends LogEvent {
    private final int statusCode;
    private final String errorCode;

    public ErrorLog(String timestamp, String endpoint, String message, int statusCode, String errorCode) {
        super(timestamp, endpoint, message);

        if (statusCode < 400 || statusCode > 599) {
            throw new IllegalArgumentException("not in between of range!!(statusCode)");
        }
        if (errorCode == null || errorCode.isBlank()) {
            throw new IllegalArgumentException("ErrorCode cannot be blank");
        }
        this.statusCode = statusCode;
        this.errorCode = errorCode;

    }

    public int getStatusCode() {
        return statusCode;
    }

    public String getErrorCode() {
        return errorCode;
    }

    @Override
    public String getLevel() {
        return "ERROR";
    }

    @Override
    public int getSeverityScore() {
        if (getStatusCode() >= 500) {
            return 10;
        }
        return 7;

    }
}
