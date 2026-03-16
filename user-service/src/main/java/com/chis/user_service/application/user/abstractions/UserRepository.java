package com.chis.user_service.application.user.abstractions;

import com.chis.user_service.domain.user.User;
import org.jmolecules.ddd.annotation.Repository;

import java.util.Optional;

@Repository
public interface UserRepository {
    Optional<User> findByEmail(String email);
    User save(User user);
}
