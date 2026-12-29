package org.vlada.mppbot.bot.services;

import org.springframework.context.MessageSource;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
public class LocalisationService {
    private final MessageSource messageSource;

    public LocalisationService(MessageSource messageSource) {
        this.messageSource = messageSource;
    }

    public String getLocalisedMessage(String key, Locale locale, Object... args) {
        return messageSource.getMessage(key, args, locale);
    }
}