package org.vlada.mppbot.bot.model.repo;

import org.springframework.data.repository.CrudRepository;
import org.vlada.mppbot.bot.model.PainEntry;

import java.util.List;

public interface PainEntryRepository extends CrudRepository<PainEntry, Long> {
    List<PainEntry> findAllByChatIdOrderByCreatedAtDesc(Long chatId);
}
