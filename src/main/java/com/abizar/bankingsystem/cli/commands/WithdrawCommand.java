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
public class WithdrawCommand implements Command {
    private final AccountService accountService;
    private final Scanner scanner = new Scanner(System.in);

    @Override
    public void execute(UserSession userSession) {
        User user = userSession.getCurrentUser();

        if (user == null) {
            System.out.println("Trying to withdraw from thin air?");
            System.out.println("Even magicians log in first.");
            return;
        }

        System.out.println("\n═══════════════ WITHDRAW ═══════════════");
        System.out.print("Enter amount to withdraw: ");
        double amount = Double.parseDouble(scanner.nextLine());

        if (amount <= 0) {
            System.out.println("Amount must be greater than 0.");
            return;
        }

        User updatedUser = accountService.withdraw(user.getId(), amount);
        userSession.setCurrentUser(updatedUser);
        System.out.printf("Withdrawn %.2f. Remaining balance %.2f%n", amount, updatedUser.getBalance());
    }
}
