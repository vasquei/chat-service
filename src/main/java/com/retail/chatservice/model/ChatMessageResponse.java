package com.retail.chatservice.model;

public class ChatMessageResponse {

    private String reply;
    private String sessionId;

    public ChatMessageResponse() {
    }

    public ChatMessageResponse(String reply, String sessionId) {
        this.reply = reply;
        this.sessionId = sessionId;
    }

    public String getReply() {
        return reply;
    }

    public void setReply(String reply) {
        this.reply = reply;
    }

    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }
}

