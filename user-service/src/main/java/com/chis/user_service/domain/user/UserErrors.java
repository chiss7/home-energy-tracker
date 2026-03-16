package com.chis.user_service.domain.user;

import com.chis.user_service.shared.result.Error;
import lombok.experimental.UtilityClass;

@UtilityClass
public class UserErrors {
    public static Error userAlreadyExists(String email) {
        return Error.conflict(
                "USER_ALREADY_EXISTS",
                String.format("A user with email '%s' already exists.", email)
        );
    }
}
