package org.vlada.mppbot.bot.model.repo;

import org.springframework.data.repository.CrudRepository;
import org.vlada.mppbot.bot.model.ChatState;

import java.util.Optional;

public interface ChatStateRepository  extends CrudRepository<ChatState, Long> {
    Optional<ChatState> findByChatId(Long chatId);
}
