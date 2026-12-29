package org.vlada.mppbot.bot.commands;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboard;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardRow;
import org.vlada.mppbot.bot.events.MessageEvent;
import org.vlada.mppbot.bot.services.LocalisationService;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Component
public class LanguageCommand implements Command {
    public static final String LANG_RU = "lang_ru";
    public static final String LANG_EN = "lang_en";

    private final ApplicationEventPublisher eventPublisher;
    private final LocalisationService localisationService;

    public LanguageCommand(ApplicationEventPublisher eventPublisher, LocalisationService localisationService){
        this.eventPublisher = eventPublisher;
        this.localisationService = localisationService;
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
                    .replyMarkup(languageInline(locale))
                    .build();
            eventPublisher.publishEvent(new MessageEvent(this, message));
        }
    }

    private ReplyKeyboard languageInline(Locale locale) {
        List<InlineKeyboardRow> rows = new ArrayList<>();
        rows.add(new InlineKeyboardRow(InlineKeyboardButton.builder()
                .text(localisationService.getLocalisedMessage( "language.ru", locale))
                .callbackData(LANG_RU)
                .build()));
        rows.add(new InlineKeyboardRow(InlineKeyboardButton.builder()
                .text(localisationService.getLocalisedMessage( "language.en", locale))
                .callbackData(LANG_EN)
                .build()));
        return InlineKeyboardMarkup
                .builder()
                .keyboard(rows)
                .build();
    }

    @Override
    public String getCommand() {
        return CommandName.LANGUAGE.getName();
    }
}

