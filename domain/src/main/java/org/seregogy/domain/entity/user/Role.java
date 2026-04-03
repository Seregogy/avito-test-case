package org.seregogy.domain.entity.user;

public enum Role {
    User,
    Admin;

    /**
     * Проверяет, соответствует ли текущая роль, запрашиваемой
     * @param role Запрашиваемая роль
     */
    public Boolean require(Role role) {
        return this == role;
    }
}
