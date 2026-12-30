package org.vlada.mppbot.bot.services;

import org.springframework.stereotype.Service;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboard;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardRow;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardRow;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Service
public class KeyboardService {
    public static final String LANG_RU = "lang_ru";
    public static final String LANG_EN = "lang_en";

    private final LocalisationService localisationService;

    public KeyboardService(LocalisationService localisationService) {
        this.localisationService = localisationService;
    }

    public ReplyKeyboard mainMenu(Locale locale) {
        List<KeyboardRow> keyboard = new ArrayList<>();
        // First row
        KeyboardRow row1 = new KeyboardRow();
        row1.add(localisationService.getLocalisedMessage("menu.view_all", locale));
        keyboard.add(row1);
        // Second row
        KeyboardRow row2 = new KeyboardRow();
        row2.add(localisationService.getLocalisedMessage("menu.make_new_entry", locale));
        keyboard.add(row2);

        // Keyboard settings
        ReplyKeyboardMarkup keyboardMarkup = new ReplyKeyboardMarkup(keyboard);
        keyboardMarkup.setResizeKeyboard(true);
        keyboardMarkup.setOneTimeKeyboard(false);

        return keyboardMarkup;
    }

    public ReplyKeyboardMarkup yesNoKeyboard(Locale locale) {
        KeyboardRow row1 = new KeyboardRow();
        row1.add(localisationService.getLocalisedMessage("system.yes", locale));
        KeyboardRow row2 = new KeyboardRow();
        row2.add(localisationService.getLocalisedMessage("system.no", locale));

        ReplyKeyboardMarkup markup = new ReplyKeyboardMarkup(List.of(row1, row2));
        markup.setResizeKeyboard(true);
        markup.setOneTimeKeyboard(false);
        return markup;
    }

    public ReplyKeyboard languageInline(Locale locale) {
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

    public ReplyKeyboardMarkup notesKeyboard(Locale locale) {
        KeyboardRow row = new KeyboardRow();
        row.add(localisationService.getLocalisedMessage("system.no", locale));
        ReplyKeyboardMarkup markup = new ReplyKeyboardMarkup(List.of(row));
        markup.setResizeKeyboard(true);
        markup.setOneTimeKeyboard(false);
        return markup;
    }

}
