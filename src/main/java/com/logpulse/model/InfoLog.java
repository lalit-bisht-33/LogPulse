package com.logpulse.model;

public class InfoLog extends LogEvent {

    public InfoLog(String timestamp, String endpoint, String message) {

        //call constructor of parent and there it initialize these variables
        super(timestamp, endpoint, message);
    }

    @Override
    public String getLevel() {
        return "INFO";
    }

    @Override
    public int getSeverityScore() {
        return 1;
    }
}