package org.vlada.mppbot.bot.commands;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.vlada.mppbot.bot.events.MessageEvent;
import org.vlada.mppbot.bot.services.KeyboardService;

@Component
public class MakeEntryCommand implements Command{

    private final ApplicationEventPublisher eventPublisher;
    private final KeyboardService keyboardService;

    public MakeEntryCommand(ApplicationEventPublisher eventPublisher, KeyboardService keyboardService) {
        this.eventPublisher = eventPublisher;
        this.keyboardService = keyboardService;
    }

    @Override
    public boolean canHandle(Update update) {
        if(!update.hasMessage() || !update.getMessage().hasText()){
            return false;
        }

        return update.getMessage().getText().equals("/make_entry");
    }

    @Override
    public void handle(Update update) {
        if (update.hasMessage() && update.getMessage().hasText()) {

            Long chatId = update.getMessage().getChatId();

            SendMessage message = SendMessage // Create a message object
                    .builder()
                    .chatId(chatId)
                    .text("Make an entry")
                    .replyMarkup(keyboardService.mainMenu(chatId))
                    .build();
            eventPublisher.publishEvent(new MessageEvent(this, message));
        }
    }

    @Override
    public String getCommand() {
        return CommandName.MAKE_ENTRY.getName();
    }
}