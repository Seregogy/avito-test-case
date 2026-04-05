package org.seregogy.domain.entity.exception;

import lombok.Builder;
import lombok.Getter;
import org.seregogy.domain.entity.user.Role;

/**
 * Роль пользователя несоответствует требуемой роли бизнес-сценария
 */
@Getter
@Builder
public class ContextualUnsupportedRoleException extends Exception {
    private Role expectedRole;
    private Role actualRole;
}