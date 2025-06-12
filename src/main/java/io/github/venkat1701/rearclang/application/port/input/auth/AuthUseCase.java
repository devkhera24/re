package io.github.venkat1701.rearclang.application.port.input.auth;

public interface AuthUseCase {
    String login(String username, String password);
    String refreshToken(String refreshToken);
    boolean validateToken(String token);
}
