package org.vlada.mppbot.bot.commands;

import org.telegram.telegrambots.meta.api.objects.Update;

import java.util.Locale;

public interface Command {
    boolean canHandle(Update update, Locale locale);

    void handle(Update update, Locale locale);

    String getCommand();
}
