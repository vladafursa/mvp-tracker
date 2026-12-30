package org.vlada.mppbot.bot.commands;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.vlada.mppbot.bot.events.MessageEvent;
import org.vlada.mppbot.bot.model.ChatState;
import org.vlada.mppbot.bot.model.PainEntry;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardRow;
import org.vlada.mppbot.bot.services.ChatSessionService;
import org.vlada.mppbot.bot.services.LocalisationService;
import org.vlada.mppbot.bot.services.PainService;
import org.vlada.mppbot.bot.utils.EntriesFormatter;
import org.vlada.mppbot.bot.utils.General;

import java.util.List;
import java.util.Locale;

@Service
public class DialogHandler {

    private final ChatSessionService chatSessionService;
    private final ApplicationEventPublisher eventPublisher;
    private final LocalisationService localisationService;
    private final EntriesFormatter entriesFormatter;
    private final PainService painService;

    public DialogHandler(ChatSessionService chatSessionService,
                         ApplicationEventPublisher eventPublisher, LocalisationService localisationService, EntriesFormatter entriesFormatter, PainService painService) {
        this.chatSessionService = chatSessionService;
        this.eventPublisher = eventPublisher;
        this.localisationService = localisationService;
        this.entriesFormatter = entriesFormatter;
        this.painService = painService;
    }

    public void handle(Update update, ChatState state, Locale locale) {
        String text = update.getMessage().getText();
        Long chatId = state.getChatId();

        DialogState dialogState;
        try {
            dialogState = DialogState.valueOf(state.getState());
        } catch (NullPointerException | IllegalArgumentException e) {
            chatSessionService.reset(state);
            send(chatId, "Something went wrong. Start over: /make_entry");
            return;
        }

        switch (dialogState) {
            case AWAITING_WHAT -> {
                state.setDraftWhat(text);
                advance(state, DialogState.AWAITING_DURATION, "dialogue.duration", locale);
            }
            case AWAITING_DURATION -> {
                state.setDraftDuration(text);
                advance(state, DialogState.AWAITING_INTENSITY, "dialogue.intensity", locale);
            }
            case AWAITING_INTENSITY -> {
                Integer intensity = General.parseInt(text);
                if (intensity == null || intensity < 1 || intensity > 10) {
                    sendLocalised(chatId, "dialogue.number_validation", locale);
                    return;
                }
                state.setDraftIntensity(intensity);
                advance(state, DialogState.AWAITING_APPROX_TIME, "dialogue.time", locale);
            }
            case AWAITING_APPROX_TIME -> {
                state.setDraftApproxTime(text);
                advance(state, DialogState.AWAITING_NOTES, "dialogue.notes", locale);
            }
            case AWAITING_NOTES -> {
                state.setDraftNotes(isNo(text, locale) ? null : text);
                state.setState(DialogState.AWAITING_CONFIRM.name());
                chatSessionService.save(state);
                sendConfirm(chatId, state, locale);
            }
            case AWAITING_CONFIRM -> {
                if (isYes(text, locale)) {
                    saveEntry(state);
                    chatSessionService.reset(state);
                    sendLocalised(chatId, "dialogue.saved", locale);
                } else {
                    chatSessionService.reset(state);
                    sendLocalised(chatId, "dialogue.cancelled", locale);
                }
            }
            default -> {
                chatSessionService.reset(state);
                sendLocalised(chatId, "dialogue.failure", locale);
            }
        }
    }

    private void advance(ChatState state, DialogState next, String messageKey, Locale locale) {
        state.setState(next.name());
        chatSessionService.save(state);
        sendLocalised(state.getChatId(), messageKey, locale);
    }

    private void saveEntry(ChatState state) {
        painService.saveWithFields(
                state.getChatId(),
                state.getDraftWhat(),
                state.getDraftDuration(),
                state.getDraftIntensity(),
                state.getDraftApproxTime(),
                state.getDraftNotes()
        );
    }

    private void sendConfirm(Long chatId, ChatState state, Locale locale) {
        PainEntry draft = new PainEntry();
        draft.setWhat(state.getDraftWhat());
        draft.setDuration(state.getDraftDuration());
        draft.setIntensity(state.getDraftIntensity());
        draft.setApproxTime(state.getDraftApproxTime());
        draft.setNotes(state.getDraftNotes());

        String summary = localisationService.getLocalisedMessage("dialogue.confirm_header", locale)
                + "\n"
                + entriesFormatter.formatEntry(draft, locale)
                + "\n\n"
                + localisationService.getLocalisedMessage("dialogue.confirm_save", locale);

        SendMessage msg = SendMessage.builder()
                .chatId(chatId)
                .text(summary)
                .replyMarkup(yesNoKeyboard(locale))
                .build();
        eventPublisher.publishEvent(new MessageEvent(this, msg));
    }

    private ReplyKeyboardMarkup yesNoKeyboard(Locale locale) {
        KeyboardRow row1 = new KeyboardRow();
        row1.add(localisationService.getLocalisedMessage("system.yes", locale));
        KeyboardRow row2 = new KeyboardRow();
        row2.add(localisationService.getLocalisedMessage("system.no", locale));

        ReplyKeyboardMarkup markup = new ReplyKeyboardMarkup(List.of(row1, row2));
        markup.setResizeKeyboard(true);
        markup.setOneTimeKeyboard(false);
        return markup;
    }

    private boolean isYes(String text, Locale locale) {
        return text.equalsIgnoreCase(localisationService.getLocalisedMessage("system.yes", locale));
    }

    private boolean isNo(String text, Locale locale) {
        return text.equalsIgnoreCase(localisationService.getLocalisedMessage("system.no", locale));
    }

    private void sendLocalised(Long chatId, String key, Locale locale) {
        send(chatId, localisationService.getLocalisedMessage(key, locale));
    }

    private void send(Long chatId, String text) {
        SendMessage msg = SendMessage.builder()
                .chatId(chatId)
                .text(text)
                .build();
        eventPublisher.publishEvent(new MessageEvent(this, msg));
    }
}