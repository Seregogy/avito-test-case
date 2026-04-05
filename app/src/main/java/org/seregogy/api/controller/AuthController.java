package org.seregogy.api.controller;

import lombok.RequiredArgsConstructor;
import org.seregogy.api.dto.DummyLoginRequest;
import org.seregogy.api.dto.LoginResponse;
import org.seregogy.api.dto.RegisterUserRequest;
import org.seregogy.api.dto.RegisterUserResponse;
import org.seregogy.domain.entity.exception.InvalidCredentialsException;
import org.seregogy.domain.entity.exception.UserNotFoundException;
import org.seregogy.domain.entity.user.Role;
import org.seregogy.domain.usecase.user.CreateUserUseCase;
import org.seregogy.domain.usecase.user.LoginUserUseCase;
import org.seregogy.jwt.JwtService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class AuthController {
    private final CreateUserUseCase createUser;
    private final LoginUserUseCase loginUser;
    private final JwtService jwtService;

    private static final Map<Role, UUID> dummyIds = Map.ofEntries(
        Map.entry(Role.Admin, UUID.fromString("123e4567-e89b-12d3-a456-426614174001")),
        Map.entry(Role.User, UUID.fromString("123e4567-e89b-12d3-a456-426614174000"))
    );

    @PostMapping("/dummyLogin")
    public LoginResponse dummyLogin(@RequestBody DummyLoginRequest request) {
        return new LoginResponse(
                jwtService.generateToken(dummyIds.get(request.getRole()))
        );
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public RegisterUserResponse registerUser(@RequestBody RegisterUserRequest request) {
        return new RegisterUserResponse(
                createUser.execute(request.toDomain(), request.getPassword())
        );
    }


    @PostMapping("/login")
    public LoginResponse loginUser(@RequestBody RegisterUserRequest request)
            throws UserNotFoundException, InvalidCredentialsException {

        return new LoginResponse(
                jwtService.generateToken(
                        loginUser.execute(request.getEmail(), request.getPassword()).getId()
                )
        );
    }
}
