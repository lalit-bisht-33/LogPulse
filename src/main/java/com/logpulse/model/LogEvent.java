package com.logpulse.model;

//abstract says "cannot be instantiated."
public abstract class LogEvent {
    // 'private final' protects data from outside changes (Encapsulation)
    private final String timestamp;
    private final String endpoint;
    private final String message;

    // Constructor runs whenever a child class calls super(...)
    //Why NOT public?==>prevents unauthorized anonymous subclasses
    //Constructors of an abstract class should not be declared public
    //tells anyone reading the class signature that this constructor
    // exists exclusively for child classes calling super(...)
    protected LogEvent(String timestamp, String endpoint, String message) {
        if (timestamp == null || timestamp.isBlank()) {
            throw new IllegalArgumentException("Timestamp cannot be blank");
        }
        if (endpoint == null || endpoint.isBlank()) {
            throw new IllegalArgumentException("Endpoint cannot be blank");
        }
        if (message == null || message.isBlank()) {
            throw new IllegalArgumentException("Message cannot be blank");
        }
        this.timestamp = timestamp;
        this.endpoint = endpoint;
        this.message = message;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public String getEndpoint() {
        return endpoint;
    }

    public String getMessage() {
        return message;
    }

    // Abstract methods: every child class MUST provide its own version

    //getlevel
    public abstract String getLevel();
    public abstract int getSeverityScore();

    // Polymorphic method: calls the child's getLevel() and getSeverityScore() at runtime
    //FORMAT-->[ERROR] /api/login - Database timeout (Severity: 3)

    public String formatSummary() {
        return "[" + getLevel() + "] " + endpoint + " - " + message
                + " (Severity: " + getSeverityScore() + ")";
    }

    /*In Main  LogEvent event = new ErrorLog("10:15:00", "/api/pay", "Card declined");
    System.out.println(event.formatSummary());*/

    //Even though the variable type on the left is LogEvent (the parent), the actual object
    // created in memory on the right is ErrorLog (the child).
}