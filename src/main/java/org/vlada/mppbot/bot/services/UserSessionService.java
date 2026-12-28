package org.vlada.mppbot.bot.services;

import org.springframework.stereotype.Service;
import org.vlada.mppbot.bot.model.UserSession;
import org.vlada.mppbot.bot.model.repo.UserSessionRepository;


import java.util.Locale;
import java.util.Optional;

@Service
public class UserSessionService {

    private final UserSessionRepository userSessionRepository;

    public UserSessionService(UserSessionRepository userSessionRepository) {
        this.userSessionRepository = userSessionRepository;
    }

    public UserSession getOrCreateUserSession(Long chatId){
        Optional<UserSession> userSession = userSessionRepository.findByChatId(chatId);
        return userSession.orElseGet(() -> {
            UserSession newSession = new UserSession();
            newSession.setChatId(chatId);
            newSession.setLocale("en");
            return userSessionRepository.save(newSession);
        });
    }

    public void setLocale(
            Long chatId,
            String locale
    ) {
        UserSession userSession = getOrCreateUserSession(chatId);
        userSession.setLocale(locale);
        userSessionRepository.save(userSession);
    }

    public Locale getLocale(Long chatId) {
        return Locale.forLanguageTag(getOrCreateUserSession(chatId).getLocale());
    }

    public void saveUserSession(){

    }

    public void deleteUsersession(){

    }
}
