package com.abizar.bankingsystem.cli.commands;

import com.abizar.bankingsystem.cli.Command;
import com.abizar.bankingsystem.dto.response.TransferResponse;
import com.abizar.bankingsystem.entities.User;
import com.abizar.bankingsystem.repositories.UserRepository;
import com.abizar.bankingsystem.services.AccountService;
import com.abizar.bankingsystem.session.UserSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
@RequiredArgsConstructor
public class TransferCommand implements Command {
    private final AccountService accountService;
    private final UserRepository userRepository;

    private final Scanner scanner = new Scanner(System.in);

    @Override
    public void execute(UserSession userSession) {
        User sender = userSession.getCurrentUser();

        if (sender == null) {
            System.out.println("Ah yes, transferring funds from your imagination.");
            System.out.println("Please log in to unlock reality.");
            return;
        }

        System.out.println("\n══════════════ TRANSFER ═════════════");
        System.out.print("Enter receiver's email: ");
        String receiverEmail = scanner.nextLine();

        System.out.print("Enter amount to transfer: ");
        double amount;

        try {
            amount  =  Double.parseDouble(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please try again.");
            return;
        }

        TransferResponse transferResponse = accountService.transfer(sender.getEmail(), receiverEmail, amount);
        System.out.println(transferResponse.getMessage());

        if (transferResponse.isSuccess()) {
            User updatedUser = userRepository.findById(sender.getId()).orElse(sender);
            userSession.setCurrentUser(updatedUser);
            System.out.printf("New balance is %.2f%n", updatedUser.getBalance());
        }
    }
}
