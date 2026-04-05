package org.seregogy.api.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.seregogy.domain.entity.user.User;

@Data
@NoArgsConstructor
@Getter
@AllArgsConstructor
public class RegisterUserResponse {
    private User user;
}
