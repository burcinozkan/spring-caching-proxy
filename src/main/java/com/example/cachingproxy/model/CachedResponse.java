package com.example.cachingproxy.model;

public class CachedResponse {
    private final String body;
    private final long timeStamp;

    public CachedResponse(String body, long timeStamp) {
        this.body = body;
        this.timeStamp = timeStamp;
    }

    public String getBody() {
        return body;
    }

    public long getTimeStamp() {
        return timeStamp;
    }
}
