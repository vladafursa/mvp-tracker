package org.vlada.mppbot.bot.commands;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.vlada.mppbot.bot.events.MessageEvent;
import org.vlada.mppbot.bot.services.KeyboardService;
import org.vlada.mppbot.bot.services.LocalisationService;
import org.vlada.mppbot.bot.services.MessageSender;

import java.util.Locale;

@Component
public class LanguageCommand implements Command {

    private final ApplicationEventPublisher eventPublisher;
    private final LocalisationService localisationService;
    private final MessageSender messageSender;
    private final KeyboardService keyboardService;

    public LanguageCommand(ApplicationEventPublisher eventPublisher, LocalisationService localisationService, MessageSender messageSender, KeyboardService keyboardService){
        this.eventPublisher = eventPublisher;
        this.localisationService = localisationService;
        this.messageSender = messageSender;
        this.keyboardService = keyboardService;
    }


    @Override
    public boolean canHandle(Update update, Locale locale) {
        if(!update.hasMessage() || !update.getMessage().hasText()){
            return false;
        }

        String localisedMessage = localisationService.getLocalisedMessage(
                "menu.language",
                locale
        );
        return update.getMessage().getText().equals(localisedMessage);
    }

    @Override
    public void handle(Update update, Locale locale) {
        if (update.hasMessage() && update.getMessage().hasText()) {

            long chatId = update.getMessage().getChatId();
            String localisedMessage = localisationService.getLocalisedMessage(
                    "language.select",
                    locale
            );

            SendMessage message = SendMessage // Create a message object
                    .builder()
                    .chatId(chatId)
                    .text(localisedMessage)
                    .replyMarkup(keyboardService.languageInline(locale))
                    .build();
            eventPublisher.publishEvent(new MessageEvent(this, message));
        }
    }


    @Override
    public String getCommand() {
        return CommandName.LANGUAGE.getName();
    }
}

