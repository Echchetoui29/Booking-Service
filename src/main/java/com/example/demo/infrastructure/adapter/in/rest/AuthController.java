package com.example.demo.infrastructure.adapter.in.rest;

import com.example.demo.infrastructure.adapter.out.persistence.mongo.AppUserDocument;
import com.example.demo.infrastructure.adapter.out.persistence.mongo.MongoAppUserRepository;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationServiceException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Base64;
import java.util.Set;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final MongoAppUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    public AuthController(MongoAppUserRepository userRepository,
                          PasswordEncoder passwordEncoder,
                          AuthenticationManager authenticationManager) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        String username = request.username().trim();
        String email = request.email().trim();

        if (username.isEmpty() || email.isEmpty()) {
            return ResponseEntity.badRequest()
                    .body(AuthResponse.failure("Username and email must not be blank"));
        }

        if (userRepository.existsByUsernameIgnoreCase(username)) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(AuthResponse.failure("Username already exists"));
        }

        if (userRepository.existsByEmailIgnoreCase(email)) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(AuthResponse.failure("Email already exists"));
        }

        AppUserDocument user = new AppUserDocument(
                null,
                username,
                email,
                passwordEncoder.encode(request.password()),
                Set.of("USER"),
                Instant.now()
        );

        userRepository.save(user);

        String basicHeader = buildBasicHeader(username, request.password());
        return ResponseEntity.status(HttpStatus.CREATED)
        .body(AuthResponse.success("Registration successful", username, basicHeader));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
    String username = request.username().trim();
    if (username.isEmpty()) {
        return ResponseEntity.badRequest()
            .body(AuthResponse.failure("Username must not be blank"));
    }

        try {
            authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(username, request.password())
            );
        } catch (BadCredentialsException ex) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
            .body(AuthResponse.failure("Invalid credentials"));
    } catch (AuthenticationServiceException ex) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
            .body(AuthResponse.failure("Authentication service error"));
    } catch (AuthenticationException ex) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
            .body(AuthResponse.failure("Authentication failed"));
        }

        String basicHeader = buildBasicHeader(username, request.password());
    return ResponseEntity.ok(AuthResponse.success("Login successful", username, basicHeader));
    }

    private String buildBasicHeader(String username, String password) {
        String raw = username + ":" + password;
        return "Basic " + Base64.getEncoder().encodeToString(raw.getBytes(StandardCharsets.UTF_8));
    }

    public record RegisterRequest(
            @NotBlank String username,
            @NotBlank @Email String email,
            @NotBlank @Size(min = 6, max = 100) String password
    ) {
    }

    public record LoginRequest(
            @NotBlank String username,
            @NotBlank String password
    ) {
    }

    public record AuthResponse(String status, String message, String username, String authorizationHeader) {
        public static AuthResponse success(String message, String username, String authorizationHeader) {
            return new AuthResponse("success", message, username, authorizationHeader);
        }

        public static AuthResponse failure(String message) {
            return new AuthResponse("error", message, "", "");
        }
    }
}
