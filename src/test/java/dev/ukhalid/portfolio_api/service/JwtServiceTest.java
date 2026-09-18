package dev.ukhalid.portfolio_api.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class JwtServiceTest {

    private JwtService jwtService;
    private final String secret =
            "my-super-secret-key-that-is-at-least-32-characters-long";

    @BeforeEach
    void setUp() {
        this.jwtService = new JwtService(secret);
    }

    @Test
    void generateToken_ShouldGenerateValidToken() {
        String token = jwtService.generateToken();

        assertNotNull(token);
        assertTrue(jwtService.isTokenValid(token));
    }

    @Test
    void isTokenValid_shouldReturnTrueForValidToken() {
        String token = jwtService.generateToken();

        boolean result = jwtService.isTokenValid(token);

        assertTrue(result);
    }

    @Test
    void isTokenValid_shouldReturnFalseForInvalidToken() {
        String token = "invalid-token";

        boolean result = jwtService.isTokenValid(token);

        assertFalse(result);
    }

    @Test
    void isTokenValid_shouldReturnFalseForTamperedToken() {
        String token = jwtService.generateToken();

        String tamperedToken = token + "tampered";

        boolean result = jwtService.isTokenValid(tamperedToken);

        assertFalse(result);
    }

    @Test
    void isTokenValid_shouldReturnFalseForTokenSignedWithDifferentSecret() {
        JwtService differentJwtService = new JwtService(
                "another-super-secret-key-that-is-at-least-32-characters"
        );

        String token = differentJwtService.generateToken();

        boolean result = jwtService.isTokenValid(token);

        assertFalse(result);
    }
}
