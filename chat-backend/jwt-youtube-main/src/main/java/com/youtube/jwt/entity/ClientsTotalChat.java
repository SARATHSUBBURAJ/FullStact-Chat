package com.youtube.jwt.entity;

import java.time.LocalDateTime;

public class ClientsTotalChat {

    public String senderName;
    private String messageContent;
    public String isRead;
    private LocalDateTime sentAt;

    public String getSenderName() {
        return senderName;
    }

    public LocalDateTime getSentAt() {
        return sentAt;
    }

    public String getIsRead() {
        return isRead;
    }

    public String getMessageContent() {
        return messageContent;
    }

    public void setSenderName(String senderName) {
        this.senderName = senderName;
    }

    public void setMessageContent(String messageContent) {
        this.messageContent = messageContent;
    }

    public void setIsRead(String isRead) {
        this.isRead = isRead;
    }

    public void setSentAt(LocalDateTime sentAt) {
        this.sentAt = sentAt;
    }

    public ClientsTotalChat() {
    }

    public ClientsTotalChat(String senderName, String messageContent, String isRead, LocalDateTime sentAt) {
        this.senderName = senderName;
        this.messageContent = messageContent;
        this.isRead = isRead;
        this.sentAt = sentAt;
    }
}
