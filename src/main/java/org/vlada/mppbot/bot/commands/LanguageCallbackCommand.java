package org.vlada.mppbot.bot.commands;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.vlada.mppbot.bot.events.MessageEvent;
import org.vlada.mppbot.bot.services.KeyboardService;
import org.vlada.mppbot.bot.services.LocalisationService;
import org.vlada.mppbot.bot.services.UserSessionService;

import java.util.Locale;

@Component
public class LanguageCallbackCommand implements Command {
    private final ApplicationEventPublisher eventPublisher;
    private final LocalisationService localisationService;
    private final UserSessionService userSessionService;
    private final KeyboardService keyboardService;

    public LanguageCallbackCommand(ApplicationEventPublisher eventPublisher,
                                   LocalisationService localisationService,
                                   UserSessionService userSessionService,
                                   KeyboardService keyboardService

    ) {
        this.eventPublisher = eventPublisher;
        this.localisationService = localisationService;
        this.userSessionService = userSessionService;
        this.keyboardService = keyboardService;
    }

    @Override
    public boolean canHandle(Update update, Locale locale) {
        if (!update.hasCallbackQuery()) {
            return false;
        }
        String callbackData = update.getCallbackQuery().getData();
        return callbackData.equals(LanguageCommand.LANG_RU)
                || callbackData.equals(LanguageCommand.LANG_EN);
    }

    @Override
    public void handle(Update update, Locale locale) {
        Long chatId = update.getCallbackQuery().getMessage().getChatId();
        String callbackData = update.getCallbackQuery().getData();
        if (callbackData.equals(LanguageCommand.LANG_RU)) {
            userSessionService.setLocale(chatId, "ru");
            Locale newLocale = Locale.forLanguageTag("ru");
            String switched = localisationService.getLocalisedMessage("language.switched", newLocale);
            SendMessage message = SendMessage.builder()
                    .chatId(chatId.toString())
                    .replyMarkup(keyboardService.mainMenu(newLocale))
                    .text(switched)
                    .build();
            eventPublisher.publishEvent(new MessageEvent(this, message));
        }
        else if (callbackData.equals(LanguageCommand.LANG_EN)) {
            userSessionService.setLocale(chatId, "en");
            Locale newLocale = Locale.forLanguageTag("en");
            String switched = localisationService.getLocalisedMessage("language.switched", newLocale);
            SendMessage message = SendMessage.builder()
                    .chatId(chatId.toString())
                    .replyMarkup(keyboardService.mainMenu(newLocale))
                    .text(switched)
                    .build();
            eventPublisher.publishEvent(new MessageEvent(this, message));
        }
    }

    @Override
    public String getCommand() {
        return CommandName.LANGUAGE.getName();
    }
}