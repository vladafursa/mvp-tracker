ALTER TABLE chat_state DROP CONSTRAINT chat_state_pkey;

ALTER TABLE chat_state ADD COLUMN id BIGSERIAL PRIMARY KEY;

ALTER TABLE chat_state ADD CONSTRAINT chat_state_chat_id_unique UNIQUE (chat_id);