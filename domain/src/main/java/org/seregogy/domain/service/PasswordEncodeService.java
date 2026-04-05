package org.seregogy.domain.service;

public interface PasswordEncodeService {
    String encode(String rawPassword);
    Boolean checkPassword(String rawPassword, String encodedPassword);
}
