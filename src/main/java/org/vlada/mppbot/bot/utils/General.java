package org.vlada.mppbot.bot.utils;

public final class General {
    public static Integer parseInt(String text) {
        try {
            return Integer.parseInt(text.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public static boolean isBlank(String text) {
        return text == null || text.isBlank();
    }
}
