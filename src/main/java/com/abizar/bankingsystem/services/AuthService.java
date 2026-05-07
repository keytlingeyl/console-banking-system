package com.abizar.bankingsystem.services;

import com.abizar.bankingsystem.dto.request.LoginRequest;
import com.abizar.bankingsystem.dto.request.RegisterRequest;
import com.abizar.bankingsystem.dto.response.LoginResponse;
import com.abizar.bankingsystem.dto.response.RegisterResponse;
import com.abizar.bankingsystem.entities.User;
import com.abizar.bankingsystem.enums.AccountStatus;
import com.abizar.bankingsystem.repositories.UserRepository;
import com.abizar.bankingsystem.security.PinHasher;
import com.abizar.bankingsystem.utils.CardNumberGenerator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final PinHasher pinHasher;

    public RegisterResponse register(RegisterRequest registerRequest) {
        RegisterResponse registerResponse = new RegisterResponse();

        if (userRepository.existsByEmail(registerRequest.getEmail())) {
            registerResponse.setMessage("Email already exist.");
            return registerResponse;
        }

        if (!registerRequest.getPin().matches("\\d{6}")) {
            registerResponse.setMessage("PIN must be exactly 6 digits.");
            return registerResponse;
        }

        if (registerRequest.getEmail() == null || registerRequest.getEmail().isBlank()) {
            registerResponse.setMessage("Email is required.");
            return registerResponse;
        }

        User user = new User();
        user.setFirstName(registerRequest.getFirstName());
        user.setMiddleName(registerRequest.getMiddleName());
        user.setLastName(registerRequest.getLastName());
        user.setBalance(0.00);
        user.setEmail(registerRequest.getEmail());
        user.setPin(pinHasher.hashPin(registerRequest.getPin()));

        String cardNumber;
        do {
            cardNumber = CardNumberGenerator.generateCardNumber();
        } while (userRepository.existsByCardNumber(cardNumber));

        user.setCardNumber(cardNumber);
        user.setAccountStatus(AccountStatus.ACTIVE);

        userRepository.save(user);

        registerResponse.setEmail(user.getEmail());
        registerResponse.setEmail(user.getEmail());
        registerResponse.setCardNumber(user.getCardNumber());
        registerResponse.setAccountStatus(user.getAccountStatus());
        registerResponse.setMessage("User successfully registered.");

        return registerResponse;
    }

    public LoginResponse login(LoginRequest loginRequest) {
        User user = userRepository.findByEmail(loginRequest.getEmail()).orElse(null);

        LoginResponse loginResponse = new LoginResponse();

        if (user == null) {
            loginResponse.setMessage("Email not found");
            return loginResponse;
        }

        if(user.getAccountStatus() ==  AccountStatus.LOCKED) {
            loginResponse.setMessage("Account is locked.");
            return loginResponse;
        }

        if (!pinHasher.verifyPin(loginRequest.getPin(), user.getPin())) {
            int attempts = user.getFailedAttempts() + 1;
            user.setFailedAttempts(attempts);

            if (attempts >= 3) {
                user.setAccountStatus(AccountStatus.LOCKED);
                userRepository.save(user);

                loginResponse.setMessage("Too many failed attempts. Account is locked.");
                return loginResponse;
            }
            userRepository.save(user);
            loginResponse.setMessage("Wrong pin. Attempts left: " + attempts + "/3");
            return loginResponse;
        }

        user.setFailedAttempts(0);
        userRepository.save(user);

        loginResponse.setId(user.getId());
        loginResponse.setEmail(user.getEmail());
        loginResponse.setMessage("Login successful!");

        return loginResponse;
    }
}
