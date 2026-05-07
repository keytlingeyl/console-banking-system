package com.abizar.bankingsystem.cli.commands;

import com.abizar.bankingsystem.cli.Command;
import com.abizar.bankingsystem.dto.request.RegisterRequest;
import com.abizar.bankingsystem.dto.response.RegisterResponse;
import com.abizar.bankingsystem.services.AuthService;
import com.abizar.bankingsystem.session.UserSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
@RequiredArgsConstructor
public class RegisterCommand implements Command {
    private final AuthService authService;
    private final Scanner scanner = new Scanner(System.in);

    public void execute(UserSession userSession) {
        System.out.println("\n═══════════════ REGISTER ═══════════════");

        RegisterRequest  registerRequest = new RegisterRequest();

        System.out.print("Enter your first name: ");
        registerRequest.setFirstName(scanner.next());

        System.out.print("Enter your middle name: ");
        registerRequest.setMiddleName(scanner.next());

        System.out.print("Enter your last name: ");
        registerRequest.setLastName(scanner.next());

        System.out.print("Enter your email: ");
        registerRequest.setEmail(scanner.next());

        System.out.print("Enter your 6 digit pin: ");
        registerRequest.setPin(scanner.next());

        RegisterResponse registerResponse = authService.register(registerRequest);
        System.out.println(registerResponse.getMessage());
    }
}
