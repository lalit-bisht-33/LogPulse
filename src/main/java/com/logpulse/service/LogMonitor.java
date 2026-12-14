package com.logpulse.service;

import com.logpulse.model.LogEvent;

import java.util.List;

public class LogMonitor {
    private final AlertSink alertSink;
    private final int alertThreshold;

    public LogMonitor(AlertSink alertSink, int alertThreshold){
        if(alertSink==null || alertThreshold<1){
            throw new IllegalArgumentException("AlertSink cannot be null & AlertThreshold cannot be negative or zero");
        }
        this.alertSink=alertSink;
        this.alertThreshold=alertThreshold;
    }

    public void ingest(List<LogEvent> events){
        if (events == null) {
            return;
        }
        for (LogEvent event : events) {
            if( event!=null && event.getSeverityScore() >= alertThreshold){
                alertSink.publish(event);
            }
        }
    }
}
