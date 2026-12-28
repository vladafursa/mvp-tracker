CREATE TABLE chat_state (
    chat_id BIGINT PRIMARY KEY,
    state VARCHAR(50) NOT NULL,
    draft_what TEXT,
    draft_duration TEXT,
    draft_intensity INTEGER,
    draft_approx_time TEXT,
    draft_notes TEXT
);