package org.vlada.mppbot.bot.services;

import org.springframework.stereotype.Service;
import org.vlada.mppbot.bot.commands.DialogState;
import org.vlada.mppbot.bot.model.ChatState;
import org.vlada.mppbot.bot.model.repo.ChatStateRepository;

import java.util.Optional;

@Service
public class ChatSessionService {
    private final ChatStateRepository chatStateRepository;

    public ChatSessionService(ChatStateRepository chatStateRepository) {
        this.chatStateRepository = chatStateRepository;
    }

    public ChatState getOrCreate(Long chatId) {
        Optional<ChatState> chatSession = chatStateRepository.findByChatId(chatId);
        return chatSession.orElseGet(() -> {
                    ChatState newSession = new ChatState();
                    newSession .setChatId(chatId);
                    newSession .setState(DialogState.IDLE.name());
                    return  chatStateRepository.save(newSession );
                });
    }

    public void save(ChatState state) {
        chatStateRepository.save(state);
    }

    public void startEntryDialog(ChatState state) {
        state.setState(DialogState.AWAITING_WHAT.name());
        state.setDraftWhat(null);
        state.setDraftDuration(null);
        state.setDraftIntensity(null);
        state.setDraftApproxTime(null);
        state.setDraftNotes(null);
        chatStateRepository.save(state);
    }

    public void reset(ChatState state) {
        state.setState(DialogState.IDLE.name());
        state.setDraftWhat(null);
        state.setDraftDuration(null);
        state.setDraftIntensity(null);
        state.setDraftApproxTime(null);
        state.setDraftNotes(null);
        chatStateRepository.save(state);
    }
}
