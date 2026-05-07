package com.abizar.bankingsystem.utils;

public class FormatCard {
    public static String formatCard(String number) {
        if (number == null) return "";
        return number.replaceAll("(.{4})", "$1 ").trim();
    }
}
