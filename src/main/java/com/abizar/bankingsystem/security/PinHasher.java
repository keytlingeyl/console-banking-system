package com.abizar.bankingsystem.security;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class PinHasher {
    private final BCryptPasswordEncoder  encoder = new BCryptPasswordEncoder();

    public String hashPin(String pin) {
        return encoder.encode(pin);
    }

    public boolean verifyPin(String pin, String hashPin) {
        return encoder.matches(pin, hashPin);
    }
}
