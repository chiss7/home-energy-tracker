package com.chis.user_service.api.user.create;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateUserRequest(
        @NotBlank(message = "email must not be blank")
        String email,

        @NotBlank(message = "firstName must not be blank")
        String firstName,

        @NotBlank(message = "lastName must not be blank")
        String lastName,

        @NotBlank(message = "address must not be blank")
        String address,

        @NotNull(message = "alerting must not be null")
        Boolean alerting,

        @NotNull(message = "energyAlertThreshold must not be null")
        Double energyAlertThreshold
) {
}
