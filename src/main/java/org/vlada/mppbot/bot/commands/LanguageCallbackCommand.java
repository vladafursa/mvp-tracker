package org.vlada.mppbot.bot.commands;

import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.vlada.mppbot.bot.services.KeyboardService;
import org.vlada.mppbot.bot.services.MessageSender;
import org.vlada.mppbot.bot.services.UserSessionService;

import java.util.Locale;

@Component
public class LanguageCallbackCommand implements Command {
    private final UserSessionService userSessionService;
    private final KeyboardService keyboardService;
    private final MessageSender messageSender;

    public LanguageCallbackCommand(
                           UserSessionService userSessionService,
                           KeyboardService keyboardService, MessageSender messageSender

    ) {
        this.userSessionService = userSessionService;
        this.keyboardService = keyboardService;
        this.messageSender = messageSender;
    }

    @Override
    public boolean canHandle(Update update, Locale locale) {
        if (!update.hasCallbackQuery()) {
            return false;
        }
        String callbackData = update.getCallbackQuery().getData();
        return callbackData.equals(KeyboardService.LANG_RU)
                || callbackData.equals(KeyboardService.LANG_EN);
    }

    @Override
    public void handle(Update update, Locale locale) {
        Long chatId = update.getCallbackQuery().getMessage().getChatId();
        String callbackData = update.getCallbackQuery().getData();
        if (callbackData.equals(KeyboardService.LANG_RU)) {
            userSessionService.setLocale(chatId, "ru");
            Locale newLocale = Locale.forLanguageTag("ru");
            messageSender.sendLocalised(chatId, "language.switched", keyboardService.mainMenu(newLocale), newLocale);
        }
        else if (callbackData.equals(KeyboardService.LANG_EN)) {
            userSessionService.setLocale(chatId, "en");
            Locale newLocale = Locale.forLanguageTag("en");
            messageSender.sendLocalised(chatId, "language.switched", keyboardService.mainMenu(newLocale), newLocale);
        }
    }

    @Override
    public String getCommand() {
        return CommandName.LANGUAGE.getName();
    }
}