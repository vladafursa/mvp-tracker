package org.vlada.mppbot.bot.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Table("chat_state")
public class ChatState {

    @Id
    @Column("id")
    private Long id;

    @Column("chat_id")
    private Long chatId;

    @Column("state")
    private String state;

    @Column("draft_what")
    private String draftWhat;

    @Column("draft_duration")
    private String draftDuration;

    @Column("draft_intensity")
    private Integer draftIntensity;

    @Column("draft_approx_time")
    private String draftApproxTime;

    @Column("draft_notes")
    private String draftNotes;

    public Long getChatId() {
        return chatId;
    }

    public void setChatId(Long chatId) {
        this.chatId = chatId;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getDraftWhat() {
        return draftWhat;
    }

    public void setDraftWhat(String draftWhat) {
        this.draftWhat = draftWhat;
    }

    public String getDraftDuration() {
        return draftDuration;
    }

    public void setDraftDuration(String draftDuration) {
        this.draftDuration = draftDuration;
    }

    public Integer getDraftIntensity() {
        return draftIntensity;
    }

    public void setDraftIntensity(Integer draftIntensity) {
        this.draftIntensity = draftIntensity;
    }

    public String getDraftApproxTime() {
        return draftApproxTime;
    }

    public void setDraftApproxTime(String draftApproxTime) {
        this.draftApproxTime = draftApproxTime;
    }

    public String getDraftNotes() {
        return draftNotes;
    }

    public void setDraftNotes(String draftNotes) {
        this.draftNotes = draftNotes;
    }
}