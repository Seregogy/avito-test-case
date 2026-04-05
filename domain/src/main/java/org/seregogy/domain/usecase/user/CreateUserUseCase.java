package org.seregogy.domain.usecase.user;

import lombok.RequiredArgsConstructor;
import org.seregogy.domain.entity.user.User;
import org.seregogy.domain.repository.UserRepository;
import org.seregogy.domain.service.PasswordEncodeService;

@RequiredArgsConstructor
public class CreateUserUseCase {
    private final PasswordEncodeService passwordEncodeService;
    private final UserRepository userRepository;

    public User execute(User user, String rawPassword) {
        return userRepository.create(
                user.getEmail(),
                user.getRole(),
                passwordEncodeService.encode(rawPassword)
        );
    }
}
