package org.vlada.mppbot.bot.utils;

import org.springframework.stereotype.Component;
import org.vlada.mppbot.bot.model.PainEntry;
import org.vlada.mppbot.bot.services.LocalisationService;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.LinkedHashMap;

@Component
public class EntriesFormatter {
    private static final DateTimeFormatter hourFormatter = DateTimeFormatter.ofPattern("HH:mm");
    private static final DateTimeFormatter dayFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    private final LocalisationService localisationService;

    public EntriesFormatter(LocalisationService localisationService) {
        this.localisationService = localisationService;
    }

    public String formatEntry(PainEntry entry, Locale locale) {
        StringBuilder sb = new StringBuilder();

        sb.append(entry.getCreatedAt() != null ? entry.getCreatedAt().format(hourFormatter) : "—")
                .append("\n");

        sb.append("   ")
                .append(localisationService.getLocalisedMessage("entry.what", locale))
                .append(": ").append(orDash(entry.getWhat())).append("\n");

        sb.append("   ")
                .append(localisationService.getLocalisedMessage("entry.duration", locale))
                .append(": ").append(orDash(entry.getDuration())).append("\n");

        sb.append("   ")
                .append(localisationService.getLocalisedMessage("entry.intensity", locale))
                .append(": ")
                .append(entry.getIntensity() != null ? entry.getIntensity() + "/10" : "—")
                .append("\n");

        sb.append("   ")
                .append(localisationService.getLocalisedMessage("entry.time", locale))
                .append(": ").append(orDash(entry.getApproxTime())).append("\n");

        sb.append("   ")
                .append(localisationService.getLocalisedMessage("entry.notes", locale))
                .append(": ").append(orDash(entry.getNotes()));

        return sb.toString();
    }

    public String formatConfirm(PainEntry draft, Locale locale) {
        return localisationService.getLocalisedMessage("dialogue.confirm_header", locale)
                + "\n"
                + formatEntry(draft, locale)
                + "\n\n"
                + localisationService.getLocalisedMessage("dialogue.confirm_save", locale);
    }

    public String formatAll(List<PainEntry> entries, Locale locale) {
        if (entries.isEmpty()) {
            return localisationService.getLocalisedMessage("entries.empty", locale);
        }

        Map<LocalDate, List<PainEntry>> byDay = new LinkedHashMap<>();
        for (PainEntry entry : entries) {
            LocalDate day = entry.getCreatedAt() != null
                    ? entry.getCreatedAt().toLocalDate()
                    : null;
            byDay.computeIfAbsent(day, k -> new ArrayList<>()).add(entry);
        }

        StringBuilder sb = new StringBuilder();
        sb.append(localisationService.getLocalisedMessage("entries.header", locale)
                        .replace("{count}", String.valueOf(entries.size())))
                .append("\n\n");

        int i = 1;
        for (Map.Entry<LocalDate, List<PainEntry>> dayGroup : byDay.entrySet()) {
            LocalDate day = dayGroup.getKey();
            sb.append(day != null ? day.format(dayFormatter) : "—").append("\n");

            for (PainEntry e : dayGroup.getValue()) {
                sb.append(formatEntry(e, locale)).append("\n\n");
            }
        }
        return sb.toString();
    }

    private String orDash(String s) {
        return (s == null || s.isBlank()) ? "—" : s;
    }
}
