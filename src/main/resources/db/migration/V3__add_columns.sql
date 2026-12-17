-- Flyway Migration V3: Controlled Schema Evolution (Adding New Columns Without Data Loss)
-- Demonstrates versioned updates on existing tables while preserving all existing rows.

ALTER TABLE public.users
    ADD COLUMN IF NOT EXISTS created_at TIMESTAMP(6) NOT NULL DEFAULT CURRENT_TIMESTAMP;

ALTER TABLE public.store
    ADD COLUMN IF NOT EXISTS is_active BOOLEAN NOT NULL DEFAULT TRUE;

ALTER TABLE public.riders
    ADD COLUMN IF NOT EXISTS is_available BOOLEAN NOT NULL DEFAULT TRUE;
