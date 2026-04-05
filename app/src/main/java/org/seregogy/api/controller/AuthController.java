package org.seregogy.api.controller;

import lombok.RequiredArgsConstructor;
import org.seregogy.api.dto.DummyLoginRequest;
import org.seregogy.api.dto.DummyLoginResponse;
import org.seregogy.domain.entity.user.Role;
import org.seregogy.jwt.JwtService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class AuthController {
    private final JwtService jwtService;

    private static final Map<Role, UUID> dummyIds = Map.ofEntries(
        Map.entry(Role.Admin, UUID.fromString("123e4567-e89b-12d3-a456-426614174001")),
        Map.entry(Role.User, UUID.fromString("123e4567-e89b-12d3-a456-426614174000"))
    );

    @PostMapping("/dummyLogin")
    public DummyLoginResponse dummyLogin(@RequestBody DummyLoginRequest request) {
        return new DummyLoginResponse(
                jwtService.generateToken(dummyIds.get(request.getRole()))
        );
    }

    @GetMapping("/dummyLogin")
    public DummyLoginResponse dummyLogin() {
        return new DummyLoginResponse(
                jwtService.generateToken(dummyIds.get(Role.Admin))
        );
    }
}
