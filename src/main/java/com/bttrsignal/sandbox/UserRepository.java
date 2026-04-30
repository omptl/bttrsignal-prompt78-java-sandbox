package com.bttrsignal.sandbox;

import java.util.List;
import java.util.Optional;

public interface UserRepository {
    Optional<User> findById(long id);
    List<User> findByStatus(UserStatus status);
    User save(User user);
    void deleteById(long id);
}
