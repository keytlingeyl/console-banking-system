package com.abizar.bankingsystem.cli.commands;

import com.abizar.bankingsystem.cli.Command;
import com.abizar.bankingsystem.entities.User;
import com.abizar.bankingsystem.session.UserSession;
import org.springframework.stereotype.Component;

@Component
public class BalanceCommand implements Command {
    @Override
    public void execute(UserSession userSession) {
        User user = userSession.getCurrentUser();

        if (user == null) {
            System.out.println("What are you checking?");
            System.out.println("Login first!");
            return;
        }

        System.out.println("\n═══════════ CHECK BALANCE ═══════════");
        System.out.printf("Current Balance: %.2f%n", user.getBalance());
    }
}
