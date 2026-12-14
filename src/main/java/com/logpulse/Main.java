package com.logpulse;

import com.logpulse.model.ErrorLog;
import com.logpulse.model.InfoLog;
import com.logpulse.model.LogEvent;
import com.logpulse.model.WarnLog;
import com.logpulse.service.ConsoleAlertSink;
import com.logpulse.service.LogMonitor;
import com.logpulse.service.AlertSink;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        LogEvent info = new InfoLog("2026-12-13T10:00:00Z", "/api/menu", "Menu loaded");
        LogEvent warn = new WarnLog("2026-12-13T10:01:00Z", "/api/orders", "Slow query", 1850);
        LogEvent error4xx = new ErrorLog("2026-12-13T10:02:00Z", "/api/payments", "Gateway timeout", 403, "PG_TIMEOUT");
        LogEvent error5xx = new ErrorLog("2026-12-13T10:02:00Z", "/api/payments", "Gateway timeout", 503, "PG_TIMEOUT");

        //remove error5xx later it is for testing only
        List<LogEvent> events = List.of(info, warn, error4xx, error5xx);

        for (LogEvent event : events) {
            System.out.println(event.formatSummary());
        }

        try {
            LogEvent invalidError = new ErrorLog(
                    "2026-12-13T10:05:00Z",
                    "/api/login",
                    "Testing invalid status",
                    200, // Invalid! ErrorLog only allows 400 to 599
                    "ERR_TEST"
            );
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected exception: " + e.getMessage());
        }

        AlertSink consoleSink= new ConsoleAlertSink();
        LogMonitor monitor = new LogMonitor(consoleSink,7); //put 7 because it call only errors

        monitor.ingest(events);

    }
}
