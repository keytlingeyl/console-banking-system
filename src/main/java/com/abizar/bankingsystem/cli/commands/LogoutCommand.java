package com.abizar.bankingsystem.cli.commands;

import com.abizar.bankingsystem.cli.Command;
import com.abizar.bankingsystem.session.UserSession;
import org.springframework.stereotype.Component;

@Component
public class LogoutCommand implements Command {
    @Override
    public void execute(UserSession userSession) {
        userSession.logout();
        System.out.println("Logged out successfully.");
    }
}
