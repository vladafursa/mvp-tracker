package org.vlada.mppbot.bot.services;

import org.springframework.stereotype.Service;
import org.vlada.mppbot.bot.model.PainEntry;
import org.vlada.mppbot.bot.model.repo.PainEntryRepository;

@Service
public class PainService {
    private final PainEntryRepository painEntryRepository;

    public PainService(PainEntryRepository painEntryRepository) {
        this.painEntryRepository = painEntryRepository;
    }

    public PainEntry save(PainEntry painEntry) {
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
        return painEntryRepository.save(entry);
    }

}
