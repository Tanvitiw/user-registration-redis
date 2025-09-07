package com.tsm.userregistration.domain.repository;

import com.tsm.userregistration.domain.model.User;
import java.util.Optional;

public interface UserRepository {
    User save(User user);
    Optional<User> findById(Integer userId);
    Optional<User> findByEmail(String email);
    User update(User user);
    Optional<User> login(String email, String password);
}
