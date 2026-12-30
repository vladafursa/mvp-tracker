package org.vlada.mppbot.bot.services;

import org.springframework.stereotype.Service;
import org.vlada.mppbot.bot.model.PainEntry;
import org.vlada.mppbot.bot.model.repo.PainEntryRepository;

import java.time.LocalDateTime;

@Service
public class PainService {
    private final PainEntryRepository painEntryRepository;

    public PainService(PainEntryRepository painEntryRepository) {
        this.painEntryRepository = painEntryRepository;
    }

    public PainEntry save(PainEntry painEntry) {
        if (painEntry.getCreatedAt() == null) {
            painEntry.setCreatedAt(LocalDateTime.now());
        }
        return painEntryRepository.save(painEntry);
    }

    public PainEntry saveWithFields(Long chatId,
                                    String what,
                                    String duration,
                                    Integer intensity,
                                    String approxTime,
                                    String notes) {
        PainEntry entry = new PainEntry();
        entry.setChatId(chatId);
        entry.setWhat(what);
        entry.setDuration(duration);
        entry.setIntensity(intensity);
        entry.setApproxTime(approxTime);
        entry.setNotes(notes);
        entry.setCreatedAt(LocalDateTime.now());
        return painEntryRepository.save(entry);
    }

}
