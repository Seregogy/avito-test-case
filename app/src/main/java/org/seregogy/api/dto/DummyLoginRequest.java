package org.seregogy.api.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.seregogy.domain.entity.user.Role;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Data
public class DummyLoginRequest {
    @JsonProperty("role")
    private Role role;
}
