package com.abizar.bankingsystem.utils;

import java.util.Random;

public class CardNumberGenerator {
    public static String generateCardNumber() {
        Random random = new Random();
        StringBuilder number = new StringBuilder();

        // FORDA PREFIX
        number.append("4");

        for (int i = 0; i < 14; i++) {
            number.append(random.nextInt(10));
        }

        int checkDigit = getLuhnDigit(number.toString());
        number.append(checkDigit);

        return number.toString();
    }

    // LUHN ALGO FOR CREDIT CARD NUMBER CHECKER
    private static int getLuhnDigit(String number) {
        int sum = 0;
        boolean alternate = true;
        for (int i = number.length() - 1; i >= 0; i--) {
            int digit = number.charAt(i) - '0';
            if (alternate) {
                digit *= 2;
                if (digit > 9) {
                    digit -= 9;
                }
            }

            sum += digit;
            alternate = !alternate;
        }
        return (10 - (sum % 10)) % 10;
    }
}
