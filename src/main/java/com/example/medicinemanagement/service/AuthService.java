package com.example.medicinemanagement.service;

import com.example.medicinemanagement.dto.*;
import com.example.medicinemanagement.entity.RefreshToken;
import com.example.medicinemanagement.entity.Role;
import com.example.medicinemanagement.entity.User;
import com.example.medicinemanagement.exception.BadRequestException;
import com.example.medicinemanagement.repository.UserRepository;
import com.example.medicinemanagement.security.JwtTokenProvider;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider jwtTokenProvider;
    private final RefreshTokenService refreshTokenService;

    public AuthService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            AuthenticationManager authenticationManager,
            JwtTokenProvider jwtTokenProvider,
            RefreshTokenService refreshTokenService
    ) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtTokenProvider = jwtTokenProvider;
        this.refreshTokenService = refreshTokenService;
    }

    public UserResponse register(RegisterRequest request) {
        String username = request.getUsername().trim();

        if (userRepository.existsByUsername(username)) {
            throw new BadRequestException("Username already exists");
        }

        User user = new User(
                username,
                passwordEncoder.encode(request.getPassword()),
                request.getEmail().trim(),
                Role.USER
        );

        return UserResponse.from(userRepository.save(user));
    }

    public JwtRes login(LoginRequest request) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.getUsername().trim(),
                            request.getPassword()
                    )
            );
        } catch (BadCredentialsException exception) {
            throw new BadRequestException("Username or password is incorrect");
        } catch (AuthenticationException exception) {
            throw new BadRequestException("Login failed");
        }

        User user = userRepository.findByUsername(request.getUsername().trim())
                .orElseThrow(() -> new BadRequestException("User does not exist"));

        String accessToken = jwtTokenProvider.generateAccessToken(user);
        RefreshToken refreshToken = refreshTokenService.createRefreshToken(user.getId());

        return new JwtRes(
                user.getUsername(),
                accessToken,
                refreshToken.getToken(),
                user.getRole().name()
        );
    }

    public TokenRefreshResponse refreshAccessToken(TokenRefreshRequest request) {
        RefreshToken refreshToken = refreshTokenService.findByToken(request.getRefreshToken());
        RefreshToken verifiedToken = refreshTokenService.verifyExpiration(refreshToken);

        String accessToken = jwtTokenProvider.generateAccessToken(verifiedToken.getUser());

        return new TokenRefreshResponse(accessToken, verifiedToken.getToken());
    }

    public int logout(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new BadRequestException("User does not exist"));

        return refreshTokenService.revokeAllByUserId(user.getId());
    }
}
