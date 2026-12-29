package org.vlada.mppbot.bot.commands;


import org.springframework.stereotype.Service;
import org.telegram.telegrambots.meta.api.objects.Update;

import java.util.Collection;
import java.util.Locale;

@Service
public class CommandHandler {
    private final Collection<Command> commands;

    public CommandHandler(Collection<Command> commands){
        this.commands = commands;
    }

    public void handle(Update update, Locale locale){
        for(Command command : commands){
            if(command.canHandle(update, locale)){
                command.handle(update, locale);
                return;
            }
        }
    }

}
