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

    public boolean matchesText(String text, Locale locale, String key) {
        return text != null
                && text.equalsIgnoreCase(localisationService.getLocalisedMessage(key, locale));
    }

    public boolean isMenuButton(String text, Locale locale) {
        return matchesText(text, locale, "menu.view_all")
                || matchesText(text, locale, "menu.make_new_entry")
                || matchesText(text, locale, "menu.start")
                || matchesText(text, locale, "menu.language");
    }

    public boolean isYes(String text, Locale locale) {
        return matchesText(text, locale, "system.yes");
    }

    public boolean isNo(String text, Locale locale) {
        return matchesText(text, locale, "system.no");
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
