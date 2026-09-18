package dev.ukhalid.portfolio_api.service;

import dev.ukhalid.portfolio_api.dto.AuthResponse;
import dev.ukhalid.portfolio_api.dto.LoginRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.server.ResponseStatusException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AuthServiceTest {
    private AuthService authService;

    @Mock
    private PasswordEncoder passwordEncoder;
    @Mock
    private JwtService jwtService;

    @BeforeEach
    void setup() {
        this.authService = new AuthService(passwordEncoder, jwtService, "test@email.com", "encodedPassword");
    }

    @Test
    void loginUser_ShouldLoginValidUser() {
        LoginRequest loginRequest = new LoginRequest();

        loginRequest.setEmail("test@email.com");
        loginRequest.setPassword("correctPassword");

        when(passwordEncoder.matches(
                "correctPassword",
                "encodedPassword"
        )).thenReturn(true);

        when(jwtService.generateToken())
                .thenReturn("fake-jwt-token");

        AuthResponse result = authService.loginUser(loginRequest);

        assertEquals("Login Successful", result.getMessage());
        assertEquals("fake-jwt-token", result.getToken());

        verify(passwordEncoder).matches(
                "correctPassword",
                "encodedPassword"
        );

        verify(jwtService).generateToken();
    }

    @Test
    void loginUser_ShouldReturnUnauthorisedIfEmailIsNotValid() {
        LoginRequest loginRequest = new LoginRequest();

        loginRequest.setEmail("wrong@email.com");
        loginRequest.setPassword("correctPassword");

        when(passwordEncoder.matches(
                "correctPassword",
                "encodedPassword"
        )).thenReturn(true);

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> authService.loginUser(loginRequest)
        );

        assertEquals(HttpStatus.UNAUTHORIZED, exception.getStatusCode());

        verify(passwordEncoder).matches(
                "correctPassword",
                "encodedPassword"
        );

        verify(jwtService, never()).generateToken();
    }

    @Test
    void loginUser_ShouldReturnUnauthorisedIfPasswordIsNotValid() {
        LoginRequest loginRequest = new LoginRequest();

        loginRequest.setEmail("test@email.com");
        loginRequest.setPassword("wrongPassword");

        when(passwordEncoder.matches(
                "wrongPassword",
                "encodedPassword"
        )).thenReturn(false);

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> authService.loginUser(loginRequest)
        );

        assertEquals(HttpStatus.UNAUTHORIZED, exception.getStatusCode());

        verify(passwordEncoder).matches(
                "wrongPassword",
                "encodedPassword"
        );

        verify(jwtService, never()).generateToken();
    }

}
