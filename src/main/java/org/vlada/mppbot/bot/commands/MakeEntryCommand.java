package org.vlada.mppbot.bot.commands;

import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.vlada.mppbot.bot.model.ChatState;
import org.vlada.mppbot.bot.services.ChatSessionService;
import org.vlada.mppbot.bot.services.LocalisationService;
import org.vlada.mppbot.bot.services.MessageSender;

import java.util.Locale;

@Component
public class MakeEntryCommand implements Command{

    private final ChatSessionService chatSessionService;
    private final LocalisationService localisationService;
    private final MessageSender messageSender;

    public MakeEntryCommand(ChatSessionService chatSessionService, LocalisationService localisationService, MessageSender messageSender) {
        this.chatSessionService = chatSessionService;
        this.localisationService = localisationService;
        this.messageSender = messageSender;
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
            messageSender.sendLocalised(chatId, "dialogue.what", locale);
        }
    }

    @Override
    public String getCommand() {
        return CommandName.MAKE_ENTRY.getName();
    }
}