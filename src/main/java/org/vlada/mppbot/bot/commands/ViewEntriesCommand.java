package org.vlada.mppbot.bot.commands;

import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.vlada.mppbot.bot.model.PainEntry;
import org.vlada.mppbot.bot.model.repo.PainEntryRepository;
import org.vlada.mppbot.bot.services.CommandMatcher;
import org.vlada.mppbot.bot.services.MessageSender;
import org.vlada.mppbot.bot.utils.EntriesFormatter;

import java.util.List;
import java.util.Locale;

@Component
public class ViewEntriesCommand implements Command{

    private final PainEntryRepository painEntryRepository;
    private final EntriesFormatter entriesFormatter;
    private final MessageSender messageSender;
    private final CommandMatcher matcher;

    public ViewEntriesCommand(PainEntryRepository painEntryRepository, EntriesFormatter entriesFormatter, MessageSender messageSender, CommandMatcher matcher) {
        this.painEntryRepository = painEntryRepository;
        this.entriesFormatter = entriesFormatter;
        this.messageSender = messageSender;
        this.matcher = matcher;
    }

    @Override
    public boolean canHandle(Update update, Locale locale) {
        return matcher.matchesMenuText(update, locale, "menu.view_all");
    }

    @Override
    public void handle(Update update, Locale locale) {
        if (!matcher.isTextMessage(update)) return;

        Long chatId = update.getMessage().getChatId();
        List<PainEntry> entries = painEntryRepository.findAllByChatIdOrderByCreatedAtAsc(chatId);

        messageSender.send(chatId, entriesFormatter.formatAll(entries, locale));
    }

    @Override
    public String getCommand() {
        return CommandName.VIEW_ALL.getName();
    }
}
