package org.vlada.mppbot.bot.commands;

import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.vlada.mppbot.bot.services.CommandMatcher;
import org.vlada.mppbot.bot.services.KeyboardService;
import org.vlada.mppbot.bot.services.MessageSender;

import java.util.Locale;

@Component
public class LanguageCommand implements Command {

    private final MessageSender messageSender;
    private final KeyboardService keyboardService;
    private final CommandMatcher matcher;

    public LanguageCommand(MessageSender messageSender, KeyboardService keyboardService, CommandMatcher matcher){
        this.messageSender = messageSender;
        this.keyboardService = keyboardService;
        this.matcher = matcher;
    }


    @Override
    public boolean canHandle(Update update, Locale locale) {
        return matcher.matchesMenuText(update, locale, "menu.language");
    }

    @Override
    public void handle(Update update, Locale locale) {
        if (!matcher.isTextMessage(update)) return;

        long chatId = update.getMessage().getChatId();
        messageSender.sendLocalised(chatId, "language.select", keyboardService.languageInline(locale), locale);
    }


    @Override
    public String getCommand() {
        return CommandName.LANGUAGE.getName();
    }
}

