package com.abizar.bankingsystem.cli;

import com.abizar.bankingsystem.session.UserSession;
import com.abizar.bankingsystem.utils.FormatCard;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
@RequiredArgsConstructor
public class MenuConsoleUI {
    private final CommandRegistry registry;
    private final UserSession userSession;
    private final Scanner scanner = new Scanner(System.in);

    public void start() {
        while (true) {
            if (userSession.isLoggedIn()) {
                showUserMenu();
            } else {
                showGuestMenu();
            }
            System.out.print("> ");
            String input = scanner.nextLine();

            if ((input.equals("3") && !userSession.isLoggedIn())) {
                System.out.println("Goodbye!");
                break;
            }

            registry.execute(input, userSession);
        }
    }

    public static void showGuestMenu(){
        String header = """
                
                ╔═══════════════════════════════════╗
                ║       ABIZAR BANKING SYSTEM       ║
                ╚═══════════════════════════════════╝""";
        System.out.println(header);
        System.out.println("1. Login");
        System.out.println("2. Register");
        System.out.println("3. Exit");
    }

    public void showUserMenu(){
        var user = userSession.getCurrentUser();
        String name = user.getFirstName() + " " + userSession.getMiddleInitial() + ". " + user.getLastName();
        String cardNumber = FormatCard.formatCard(user.getCardNumber());

        System.out.println("\n╔═══════════════════════════════════╗");
        System.out.printf("║ %33s ║\n", "ABS");
        System.out.printf("║ %-33s ║\n", name);
        System.out.printf("║ %-33s ║\n", cardNumber);
        System.out.println("╚═══════════════════════════════════╝");

        System.out.println("User: " + userSession.getCurrentUser().getEmail());
        System.out.println("1. Check Balance");
        System.out.println("2. Withdraw");
        System.out.println("3. Deposit");
        System.out.println("4. Transfer Money");
        System.out.println("5. Logout");
    }
}
