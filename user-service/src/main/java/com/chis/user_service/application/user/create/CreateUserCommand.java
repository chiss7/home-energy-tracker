package com.chis.user_service.application.user.create;

public record CreateUserCommand(
        String email,
        String firstName,
        String lastName,
        String address,
        boolean alerting,
        double energyAlertThreshold
) {
}
