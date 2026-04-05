package org.seregogy.domain.usecase.user;

import lombok.RequiredArgsConstructor;
import org.seregogy.domain.entity.exception.InvalidCredentialsException;
import org.seregogy.domain.entity.exception.UserNotFoundException;
import org.seregogy.domain.entity.user.User;
import org.seregogy.domain.repository.UserRepository;
import org.seregogy.domain.service.PasswordEncodeService;

@RequiredArgsConstructor
public class LoginUserUseCase {
    private final PasswordEncodeService passwordEncodeService;
    private final UserRepository userRepository;

    public User execute(String email, String rawPassword)
            throws UserNotFoundException, InvalidCredentialsException {

        if (!passwordEncodeService.checkPassword(rawPassword, userRepository.getPasswordHashed(email)))
            throw new InvalidCredentialsException("Invalid email or password");

        return userRepository.findByEmail(email);
    }
}
