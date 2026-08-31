package com.domainverse.event;

import java.time.LocalDateTime;

public class UserRegisteredEvent {
    private final Long userId;
    private final String username;
    private final String email;
    private final LocalDateTime occurredAt = LocalDateTime.now();

    public UserRegisteredEvent(Long userId, String username, String email) {
        this.userId = userId;
        this.username = username;
        this.email = email;
    }

    public Long getUserId() { return userId; }
    public String getUsername() { return username; }
    public String getEmail() { return email; }
    public LocalDateTime getOccurredAt() { return occurredAt; }
}
