package com.logpulse.model;

public class WarnLog extends LogEvent {
    private final int latencyMs;

    public WarnLog(String timestamp, String endpoint, String message, int latencyMs){
    super(timestamp, endpoint, message);
    if(latencyMs<0){
        throw new IllegalArgumentException("Cannot be negative!!");
    }

    this.latencyMs=latencyMs;
    }

    public int getLatencyMs() {
        return latencyMs;
    }

    @Override
    public int getSeverityScore() {
        return 5;
    }

    @Override
    public String getLevel() {
        return "WARN";
    }
}
