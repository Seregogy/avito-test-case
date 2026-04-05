package org.seregogy.api.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Getter
@Data
public class ErrorResponse {
    private Error error;

    public ErrorResponse(String code, String message) {
        error = new Error(code, message);
    }

    @AllArgsConstructor
    @Data
    public static class Error {
        private String code;
        private String message;
    }
}
