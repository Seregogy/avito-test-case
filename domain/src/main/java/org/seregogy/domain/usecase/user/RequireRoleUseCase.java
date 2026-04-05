package org.seregogy.domain.usecase.user;

import lombok.AllArgsConstructor;
import org.seregogy.domain.entity.exception.ContextualUnsupportedRoleException;
import org.seregogy.domain.entity.exception.UserNotFoundException;
import org.seregogy.domain.entity.user.Role;
import org.seregogy.domain.entity.user.User;
import org.seregogy.domain.repository.UserRepository;

import java.util.UUID;

@AllArgsConstructor
public class RequireRoleUseCase {
    private final UserRepository userRepository;

    public void execute(UUID userId, Role requiredRole)
            throws ContextualUnsupportedRoleException, UserNotFoundException {

        User user = userRepository.find(userId);

        if (!user.getRole().require(requiredRole))
            throw ContextualUnsupportedRoleException.builder()
                    .expectedRole(requiredRole)
                    .actualRole(user.getRole())
                    .build();
    }
}
