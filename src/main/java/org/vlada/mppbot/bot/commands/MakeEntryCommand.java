package org.vlada.mppbot.bot.commands;

import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.vlada.mppbot.bot.model.ChatState;
import org.vlada.mppbot.bot.services.ChatSessionService;
import org.vlada.mppbot.bot.services.CommandMatcher;
import org.vlada.mppbot.bot.services.MessageSender;

import java.util.Locale;

@Component
public class MakeEntryCommand implements Command{

    private final ChatSessionService chatSessionService;
    private final MessageSender messageSender;
    private final CommandMatcher matcher;

    public MakeEntryCommand(ChatSessionService chatSessionService, MessageSender messageSender, CommandMatcher matcher) {
        this.chatSessionService = chatSessionService;
        this.messageSender = messageSender;
        this.matcher = matcher;
    }

    @Override
    public boolean canHandle(Update update, Locale locale) {
        return matcher.matchesMenuText(update, locale, "menu.make_new_entry");
    }

    @Override
    public void handle(Update update, Locale locale) {
        if (!matcher.isTextMessage(update)) return;

        Long chatId = update.getMessage().getChatId();

        ChatState state = chatSessionService.getOrCreate(chatId);

        chatSessionService.startEntryDialog(state);
        messageSender.sendLocalised(chatId, "dialogue.what", locale);

    }

    @Override
    public String getCommand() {
        return CommandName.MAKE_ENTRY.getName();
    }
}