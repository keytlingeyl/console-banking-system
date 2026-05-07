package com.abizar.bankingsystem.cli;

import com.abizar.bankingsystem.cli.commands.*;
import com.abizar.bankingsystem.session.UserSession;
import org.springframework.stereotype.Component;

import java.util.HashMap;

@Component
public class CommandRegistry {
    private final HashMap<String, Command> guestCommands = new HashMap<>();
    private final HashMap<String, Command> userCommands = new HashMap<>();

    public CommandRegistry(LoginCommand loginCommand, RegisterCommand registerCommand, BalanceCommand balanceCommand,
                           WithdrawCommand withdrawCommand, DepositCommand depositCommand, TransferCommand transferCommand, LogoutCommand logoutCommand) {
        guestCommands.put("1", loginCommand);
        guestCommands.put("2", registerCommand);

        userCommands.put("1", balanceCommand);
        userCommands.put("2", withdrawCommand);
        userCommands.put("3", depositCommand);
        userCommands.put("4", transferCommand);
        userCommands.put("5", logoutCommand);
    }

    public void execute(String input, UserSession userSession) {
        Command command;

        if (userSession.isLoggedIn()) {
            command = userCommands.get(input);
        } else  {
            command = guestCommands.get(input);
        }

        if (command == null) {
            System.out.println("Invalid option");
            return;
        }

        command.execute(userSession);
    }
}
