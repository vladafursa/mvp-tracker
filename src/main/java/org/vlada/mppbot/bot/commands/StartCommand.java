package org.vlada.mppbot.bot.commands;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.vlada.mppbot.bot.events.MessageEvent;
import org.vlada.mppbot.bot.services.LocalisationService;

import java.util.Locale;

@Component
public class StartCommand implements Command{

    private final ApplicationEventPublisher eventPublisher;
    private final LocalisationService localisationService;
    private final LanguageCommand languageCommand;

    public StartCommand(ApplicationEventPublisher eventPublisher, LocalisationService localisationService, LanguageCommand languageCommand) {
        this.eventPublisher = eventPublisher;
        this.localisationService = localisationService;
        this.languageCommand = languageCommand;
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

            String localisedMessage = localisationService.getLocalisedMessage(
                    "menu.welcome",
                    locale
            );

            SendMessage message = SendMessage // Create a message object
                    .builder()
                    .chatId(chatId)
                    .text(localisedMessage)
                    .build();
            eventPublisher.publishEvent(new MessageEvent(this, message));
            languageCommand.handle(update, locale);
        }
    }

    @Override
    public String getCommand() {
        return CommandName.START.getName();
    }
}
