package org.vlada.mppbot.bot.services;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.vlada.mppbot.bot.events.MessageEvent;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboard;

import java.util.Locale;

@Service
public class MessageSender {

    private final ApplicationEventPublisher eventPublisher;
    private final LocalisationService localisationService;

    public MessageSender(ApplicationEventPublisher eventPublisher, LocalisationService localisationService) {
        this.eventPublisher = eventPublisher;
        this.localisationService = localisationService;
    }

    public void sendLocalised(Long chatId, String key, Locale locale) {
        send(chatId, localisationService.getLocalisedMessage(key, locale));
    }

    public void sendLocalised(Long chatId, String key, ReplyKeyboard markup, Locale locale) {
        send(chatId, localisationService.getLocalisedMessage(key, locale), markup);
    }

    public void send(Long chatId, String text) {
        SendMessage msg = SendMessage.builder()
                .chatId(chatId)
                .text(text)
                .build();
        eventPublisher.publishEvent(new MessageEvent(this, msg));
    }

    public void send(Long chatId, String text, ReplyKeyboard markup) {
        SendMessage msg = SendMessage.builder()
                .chatId(chatId)
                .text(text)
                .replyMarkup(markup)
                .build();
        eventPublisher.publishEvent(new MessageEvent(this, msg));
    }
}
