package com.chis.user_service.api.user.create;

import com.chis.user_service.application.user.create.CreateUserCommand;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CreateUserRequestMapper {
    CreateUserCommand toCommand(CreateUserRequest request);
}
