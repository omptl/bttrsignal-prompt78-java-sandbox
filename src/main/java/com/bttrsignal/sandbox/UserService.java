package com.bttrsignal.sandbox;

import java.util.List;
import java.util.Optional;

public class UserService {
    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public Optional<User> findById(long id) {
        if (id <= 0) {
            throw new IllegalArgumentException("id must be positive");
        }
        return repository.findById(id);
    }

    public List<User> listActive() {
        return repository.findByStatus(UserStatus.ACTIVE);
    }

    public User create(CreateUserRequest req) {
        validate(req);
        User user = new User(req.name(), req.email());
        return repository.save(user);
    }

    private void validate(CreateUserRequest req) {
        String email = req.email();
        if (email == null) {
            throw new IllegalArgumentException("invalid email");
        }
        int atIndex = email.indexOf('@');
        if (atIndex <= 0 || atIndex == email.length() - 1) {
            throw new IllegalArgumentException("invalid email");
        }
    }
}
