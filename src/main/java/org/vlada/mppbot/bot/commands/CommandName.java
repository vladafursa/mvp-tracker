package org.vlada.mppbot.bot.commands;

public enum CommandName {
    START("START"),
    MAKE_ENTRY("MAKE_ENTRY"),
    VIEW_ALL("VIEW_ALL"),
    LANGUAGE("LANGUAGE");

    private final String name;

    CommandName(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }
}
