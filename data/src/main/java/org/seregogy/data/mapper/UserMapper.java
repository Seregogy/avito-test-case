package org.seregogy.data.mapper;

import org.jetbrains.annotations.Nullable;
import org.jooq.Record;
import org.jooq.RecordMapper;
import org.seregogy.domain.entity.user.User;

import static org.seregogy.model.Tables.USERS;

public class UserMapper implements RecordMapper<Record, User> {
    @Override
    public @Nullable User map(Record record) {
        return User.builder()
                .id(record.get(USERS.ID))
                .email(record.get(USERS.EMAIL))
                .role(RoleMapper.toDomain(record.get(USERS.ROLE)))
                .registerDate(record.get(USERS.CREATED_AT).toLocalDate())
                .build();
    }
}