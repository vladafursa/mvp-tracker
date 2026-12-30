package org.vlada.mppbot.bot.commands;

import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.vlada.mppbot.bot.services.LocalisationService;
import org.vlada.mppbot.bot.services.MessageSender;

import java.util.Locale;

@Component
public class StartCommand implements Command{

    private final LocalisationService localisationService;
    private final LanguageCommand languageCommand;
    private final MessageSender messageSender;

    public StartCommand(LocalisationService localisationService, LanguageCommand languageCommand, MessageSender messageSender) {
        this.localisationService = localisationService;
        this.languageCommand = languageCommand;
        this.messageSender = messageSender;
    }

    @Override
    public boolean canHandle(Update update, Locale locale) {
        if(!update.hasMessage() || !update.getMessage().hasText()){
            return false;
        }

        String localisedMessage = localisationService.getLocalisedMessage(
                "menu.start",
                locale
        );

        return update.getMessage().getText().equals(localisedMessage);
    }

    @Override
    public void handle(Update update, Locale locale) {
        if (update.hasMessage() && update.getMessage().hasText()) {

            Long chatId = update.getMessage().getChatId();

            messageSender.sendLocalised(chatId, "menu.welcome", locale);
            languageCommand.handle(update, locale);
        }
    }

    @Override
    public String getCommand() {
        return CommandName.START.getName();
    }
}
