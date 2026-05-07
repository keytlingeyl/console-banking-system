package com.abizar.bankingsystem.cli.commands;

import com.abizar.bankingsystem.cli.Command;
import com.abizar.bankingsystem.dto.request.LoginRequest;
import com.abizar.bankingsystem.dto.response.LoginResponse;
import com.abizar.bankingsystem.entities.User;
import com.abizar.bankingsystem.repositories.UserRepository;
import com.abizar.bankingsystem.services.AuthService;
import com.abizar.bankingsystem.session.UserSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
@RequiredArgsConstructor
public class LoginCommand implements Command {
    private final AuthService authService;
    private final UserRepository userRepository;

    private final Scanner scanner = new Scanner(System.in);

    @Override
    public void execute(UserSession userSession) {
        System.out.println("\n═══════════════ LOGIN ═══════════════");

        System.out.print("Email: ");
        String username = scanner.nextLine();

        System.out.print("Password: ");
        String password = scanner.nextLine();

        LoginRequest loginRequest = new LoginRequest();
        loginRequest.setEmail(username);
        loginRequest.setPin(password);

        LoginResponse response = authService.login(loginRequest);

        System.out.println(response.getMessage());

        if (response.getId() != null) {
            User user = userRepository.findById(response.getId()).orElse(null);

            if (user != null) {
                userSession.login(user);
            }
        }
    }
}
