package com.chis.user_service.api.user;

import com.chis.user_service.api.user.create.CreateUserRequest;
import com.chis.user_service.api.user.create.CreateUserRequestMapper;
import com.chis.user_service.api.user.create.CreateUserResponse;
import com.chis.user_service.shared.api.ControllerBase;
import com.chis.user_service.shared.api.GenericResponse;
import com.chis.user_service.shared.result.Result;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController extends ControllerBase {

    private final CommandGateway commandGateway;
    private final CreateUserRequestMapper createUserRequestMapper;

    @PostMapping
    public ResponseEntity<GenericResponse<?>> createUser(@RequestBody @Valid CreateUserRequest request) {
        Result<UUID> result = commandGateway.sendAndWait(createUserRequestMapper.toCommand(request));
        return result.isSuccess() ?
                created(result.getValue().toString(), new CreateUserResponse(result.getValue())) :
                error(result.getError());
    }
}
