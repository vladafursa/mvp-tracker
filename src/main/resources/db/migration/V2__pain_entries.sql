CREATE TABLE pain_entries (
    id BIGSERIAL PRIMARY KEY,
    chat_id BIGINT NOT NULL,
    what TEXT,
    duration TEXT,
    intensity INTEGER,
    approx_time TEXT,
    notes TEXT,
    created_at TIMESTAMP DEFAULT NOW()
);