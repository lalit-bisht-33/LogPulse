package com.logpulse.service;

import com.logpulse.model.LogEvent;

public interface AlertSink {
    void publish(LogEvent event);
}
