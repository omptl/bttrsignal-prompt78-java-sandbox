package com.bttrsignal.sandbox;

import java.time.Instant;

public class User {
    private long id;
    private String name;
    private String email;
    private UserStatus status;
    private Instant createdAt;

    public User(String name, String email) {
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("invalid email");
        }
        this.name = name;
        this.email = email;
        this.status = UserStatus.ACTIVE;
        this.createdAt = Instant.now();
    }

    public long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public UserStatus getStatus() { return status; }
    public Instant getCreatedAt() { return createdAt; }

    public void deactivate() {
        this.status = UserStatus.INACTIVE;
    }
}
