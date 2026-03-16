package com.chis.user_service.persistence.user.repositories;

import com.chis.user_service.application.user.abstractions.UserRepository;
import com.chis.user_service.domain.user.User;
import com.chis.user_service.persistence.user.UserEntityMapper;
import com.chis.user_service.persistence.user.UserJpaRepository;
import com.chis.user_service.persistence.user.entities.UserEntity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserRepositoryImpl implements UserRepository {
    private final UserEntityMapper userEntityMapper;
    private final UserJpaRepository userJpaRepository;

    @Override
    public Optional<User> findByEmail(String email) {
        return userJpaRepository.findByEmail(email)
                .map(userEntityMapper::toDomain)
                .or(() -> {
                    log.warn("User with email {} not found", email);
                    return Optional.empty();
                });
    }

    @Override
    public User save(User user) {
        UserEntity savedUser = userJpaRepository.save(userEntityMapper.toEntity(user));
        return userEntityMapper.toDomain(savedUser);
    }
}
