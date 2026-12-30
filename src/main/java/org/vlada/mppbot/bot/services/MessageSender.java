package org.vlada.mppbot.bot.services;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboardMarkup;
import org.vlada.mppbot.bot.events.MessageEvent;

import java.util.Locale;

@Service
public class MessageSender {

    private final ApplicationEventPublisher eventPublisher;

    public MessageSender(ApplicationEventPublisher eventPublisher) {
        this.eventPublisher = eventPublisher;
    }

    public void send(Long chatId, String text) {
        SendMessage msg = SendMessage.builder()
                .chatId(chatId)
                .text(text)
                .build();
        eventPublisher.publishEvent(new MessageEvent(this, msg));
    }

    public void send(Long chatId, String text, ReplyKeyboardMarkup markup) {
        SendMessage msg = SendMessage.builder()
                .chatId(chatId)
                .text(text)
                .replyMarkup(markup)
                .build();
        eventPublisher.publishEvent(new MessageEvent(this, msg));
    }
}
