package org.vlada.mppbot.bot.commands;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.vlada.mppbot.bot.events.MessageEvent;
import org.vlada.mppbot.bot.model.ChatState;
import org.vlada.mppbot.bot.services.ChatSessionService;
import org.vlada.mppbot.bot.services.LocalisationService;

import java.util.Locale;

@Component
public class MakeEntryCommand implements Command{

    private final ApplicationEventPublisher eventPublisher;
    private final ChatSessionService chatSessionService;
    private final LocalisationService localisationService;

    public MakeEntryCommand(ApplicationEventPublisher eventPublisher, ChatSessionService chatSessionService, LocalisationService localisationService) {
        this.eventPublisher = eventPublisher;
        this.chatSessionService = chatSessionService;
        this.localisationService = localisationService;
    }

    @Override
    public boolean canHandle(Update update, Locale locale) {
        if(!update.hasMessage() || !update.getMessage().hasText()){
            return false;
        }

        String localisedMessage = localisationService.getLocalisedMessage(
                "menu.make_new_entry",
                locale
        );

        return update.getMessage().getText().equals(localisedMessage);
    }

    @Override
    public void handle(Update update, Locale locale) {
        if (update.hasMessage() && update.getMessage().hasText()) {

            Long chatId = update.getMessage().getChatId();

            ChatState state = chatSessionService.getOrCreate(chatId);

            chatSessionService.startEntryDialog(state);
            String localisedMessage = localisationService.getLocalisedMessage(
                    "dialogue.what",
                    locale
            );

            SendMessage message = SendMessage.builder()
                    .chatId(chatId)
                    .text(localisedMessage)
                    .build();
            eventPublisher.publishEvent(new MessageEvent(this, message));
        }
    }

    @Override
    public String getCommand() {
        return CommandName.MAKE_ENTRY.getName();
    }
}