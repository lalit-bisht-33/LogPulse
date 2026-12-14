package com.logpulse.service;

import com.logpulse.model.LogEvent;

public class ConsoleAlertSink implements AlertSink{
    @Override
    public void publish(LogEvent event) {
        System.out.println("ALERT TRIGGERED -> "+event.formatSummary());
    }
}
