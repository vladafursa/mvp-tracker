package org.vlada.mppbot.bot.commands;

import org.springframework.stereotype.Service;
import org.vlada.mppbot.bot.model.ChatState;
import org.vlada.mppbot.bot.model.repo.ChatStateRepository;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.vlada.mppbot.bot.services.ChatSessionService;
import org.vlada.mppbot.bot.services.UserSessionService;

import java.util.Locale;
import java.util.Optional;

@Service
public class UpdateRouter {
    private final CommandHandler commandHandler;
    private final DialogHandler dialogHandler;
    private final ChatSessionService chatSessionService;
    private final UserSessionService userSessionService;

    public UpdateRouter(CommandHandler commandHandler,
                        DialogHandler dialogHandler,
                        ChatSessionService chatSessionService, UserSessionService userSessionService) {
        this.commandHandler = commandHandler;
        this.dialogHandler = dialogHandler;
        this.chatSessionService = chatSessionService;
        this.userSessionService = userSessionService;
    }

    public void route(Update update) {
        if (update.hasCallbackQuery()) {
            commandHandler.handle(update, userSessionService.getLocale(
                    update.getCallbackQuery().getMessage().getChatId()));
            return;
        }

        if (!update.hasMessage() || !update.getMessage().hasText()) return;

        Long chatId = update.getMessage().getChatId();
        userSessionService.getOrCreateUserSession(chatId);
        ChatState state = chatSessionService.getOrCreate(chatId);
        Locale locale =  userSessionService.getLocale(chatId);
        if (!DialogState.IDLE.name().equals(state.getState())) {
            dialogHandler.handle(update, state, locale);
            return;
        }
        commandHandler.handle(update, locale);
    }
}
