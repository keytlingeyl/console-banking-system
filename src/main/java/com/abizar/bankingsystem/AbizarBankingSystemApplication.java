package com.abizar.bankingsystem;

import com.abizar.bankingsystem.cli.MenuConsoleUI;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class AbizarBankingSystemApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(AbizarBankingSystemApplication.class, args);
		MenuConsoleUI menu = context.getBean(MenuConsoleUI.class);
		menu.start();
	}

}
