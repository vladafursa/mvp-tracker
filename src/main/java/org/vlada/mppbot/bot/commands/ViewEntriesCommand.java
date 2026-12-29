package org.vlada.mppbot.bot.commands;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.vlada.mppbot.bot.events.MessageEvent;
import org.vlada.mppbot.bot.model.PainEntry;
import org.vlada.mppbot.bot.model.repo.PainEntryRepository;
import org.vlada.mppbot.bot.services.LocalisationService;
import org.vlada.mppbot.bot.utils.EntriesFormatter;

import java.util.List;
import java.util.Locale;

@Component
public class ViewEntriesCommand implements Command{

    private final ApplicationEventPublisher eventPublisher;
    private final PainEntryRepository painEntryRepository;
    private final LocalisationService localisationService;
    private final EntriesFormatter entriesFormatter;

    public ViewEntriesCommand(ApplicationEventPublisher eventPublisher, PainEntryRepository painEntryRepository, LocalisationService localisationService, EntriesFormatter entriesFormatter) {
        this.eventPublisher = eventPublisher;
        this.painEntryRepository = painEntryRepository;
        this.localisationService = localisationService;
        this.entriesFormatter = entriesFormatter;
    }

    @Override
    public boolean canHandle(Update update, Locale locale) {
        if(!update.hasMessage() || !update.getMessage().hasText()){
            return false;
        }

        String localisedMessage = localisationService.getLocalisedMessage(
                "menu.view_all",
                locale
        );

        return update.getMessage().getText().equals(localisedMessage);
    }

    @Override
    public void handle(Update update, Locale locale) {
        if (update.hasMessage() && update.getMessage().hasText()) {

            Long chatId = update.getMessage().getChatId();
            List<PainEntry> entries = painEntryRepository.findAllByChatIdOrderByCreatedAtAsc(chatId);

            SendMessage message = SendMessage // Create a message object
                    .builder()
                    .chatId(chatId)
                    .text(entriesFormatter.formatAll(entries, locale))
                    .build();
            eventPublisher.publishEvent(new MessageEvent(this, message));
        }
    }

    @Override
    public String getCommand() {
        return CommandName.VIEW_ALL.getName();
    }
}
