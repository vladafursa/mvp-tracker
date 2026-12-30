package org.vlada.mppbot.bot.commands;

import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.vlada.mppbot.bot.services.CommandMatcher;
import org.vlada.mppbot.bot.services.MessageSender;

import java.util.Locale;

@Component
public class StartCommand implements Command{

    private final LanguageCommand languageCommand;
    private final MessageSender messageSender;
    private final CommandMatcher matcher;

    public StartCommand(LanguageCommand languageCommand, MessageSender messageSender, CommandMatcher matcher) {
        this.languageCommand = languageCommand;
        this.messageSender = messageSender;
        this.matcher = matcher;
    }

    @Override
    public boolean canHandle(Update update, Locale locale) {
        return matcher.matchesMenuText(update, locale, "menu.start");
    }

    @Override
    public void handle(Update update, Locale locale) {
        if (!matcher.isTextMessage(update)) return;

        Long chatId = update.getMessage().getChatId();

        messageSender.sendLocalised(chatId, "menu.welcome", locale);
        languageCommand.handle(update, locale);

    }

    @Override
    public String getCommand() {
        return CommandName.START.getName();
    }
}
