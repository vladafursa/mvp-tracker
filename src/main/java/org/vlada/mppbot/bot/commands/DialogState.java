package org.vlada.mppbot.bot.commands;

public enum DialogState {
    IDLE,
    AWAITING_WHAT,
    AWAITING_DURATION,
    AWAITING_INTENSITY,
    AWAITING_APPROX_TIME,
    AWAITING_NOTES,
    AWAITING_CONFIRM
}