package com.chis.user_service.application.user.create;

import com.chis.user_service.application.user.abstractions.UserRepository;
import com.chis.user_service.domain.user.User;
import com.chis.user_service.domain.user.UserErrors;
import com.chis.user_service.shared.result.Error;
import com.chis.user_service.shared.result.Result;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.CommandHandler;
import org.springframework.stereotype.Service;

import java.time.Clock;
import java.time.LocalDateTime;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class CreateUserCommandHandler {
    private final Clock clock;
    private final UserRepository userRepository;

    @CommandHandler
    public Result<UUID> handle(CreateUserCommand command) {
        try {
            if (userRepository.findByEmail(command.email()).isPresent()) {
                return Result.failure(UserErrors.userAlreadyExists(command.email()));
            }

            LocalDateTime now = LocalDateTime.now(clock);

            User user = User.of(
                    command.firstName(),
                    command.lastName(),
                    command.email(),
                    command.address(),
                    command.alerting(),
                    command.energyAlertThreshold(),
                    now,
                    null
            );

            User savedUser = userRepository.save(user);
            log.info("User {} created successfully.", savedUser.getEmail());

            return Result.success(savedUser.getId().value());
        } catch (Exception e) {
            log.error("Error while creating user: {}", e.getMessage());
            return Result.failure(Error.failure("CreateUserCommandHandler.handle", "An error occurred while creating the user."));
        }
    }
}
