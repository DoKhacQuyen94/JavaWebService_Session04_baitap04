package org.example.session04_baitap04.reponse;

public class ApiResponse {
    private String message;
    private long timestamp;

    public ApiResponse(String message) {
        this.message = message;
        this.timestamp = System.currentTimeMillis();
    }

    // Getters là bắt buộc để Jackson có thể chuyển dịch sang JSON
    public String getMessage() { return message; }
    public long getTimestamp() { return timestamp; }
}