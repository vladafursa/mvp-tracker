package org.vlada.mppbot.bot.services;
import org.springframework.stereotype.Service;
import org.telegram.telegrambots.meta.api.objects.Update;

import java.util.Locale;

@Service
public class CommandMatcher {
    private final LocalisationService localisationService;

    public CommandMatcher(LocalisationService localisationService) {
        this.localisationService = localisationService;
    }

    public boolean isTextMessage(Update update) {
        return update.hasMessage() && update.getMessage().hasText();
    }

    public boolean matchesMenuText(Update update, Locale locale, String key) {
        if (!isTextMessage(update)) {
            return false;
        }
        String localised = localisationService.getLocalisedMessage(key, locale);
        return update.getMessage().getText().equals(localised);
    }

    public boolean matchesCallback(Update update, String... data) {
        if (!update.hasCallbackQuery()) {
            return false;
        }
        String callbackData = update.getCallbackQuery().getData();
        for (String d : data) {
            if (d.equals(callbackData)) return true;
        }
        return false;
    }
}
