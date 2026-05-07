package com.abizar.bankingsystem.cli.commands;

import com.abizar.bankingsystem.cli.Command;
import com.abizar.bankingsystem.entities.User;
import com.abizar.bankingsystem.services.AccountService;
import com.abizar.bankingsystem.session.UserSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
@RequiredArgsConstructor
public class DepositCommand implements Command {
    private final AccountService accountService;
    private final Scanner scanner = new Scanner(System.in);

    @Override
    public void execute(UserSession userSession) {
        User user = userSession.getCurrentUser();

        if (user == null) {
            System.out.println("Generous of you, but we need an users first.");
            System.out.println("Login, then we'll happily take your money.");
            return;
        }

        System.out.println("\n══════════════ DEPOSIT ══════════════");
        System.out.print("Enter amount to deposit: ");
        double amount = Double.parseDouble(scanner.nextLine());

        if (amount <= 0) {
            System.out.println("Nice try, but we can't deposit zero or negative money.");
            return;
        }

        User updatedUser = accountService.deposit(user.getId(), amount);
        userSession.setCurrentUser(updatedUser);
        System.out.printf("Deposited %.2f. New balance: %.2f%n",amount, updatedUser.getBalance());
    }
}
