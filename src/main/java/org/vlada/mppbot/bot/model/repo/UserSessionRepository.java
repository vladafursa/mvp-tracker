package org.vlada.mppbot.bot.model.repo;

import org.springframework.data.repository.ListCrudRepository;
import org.vlada.mppbot.bot.model.UserSession;

import java.util.Optional;

public interface UserSessionRepository extends ListCrudRepository<UserSession, Long> {
    Optional<UserSession> findByChatId(Long chatId);
}
