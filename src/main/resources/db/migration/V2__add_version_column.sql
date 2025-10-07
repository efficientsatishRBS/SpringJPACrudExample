-- Add version column for optimistic locking
ALTER TABLE movies 
ADD COLUMN version INT DEFAULT 0 NOT NULL;
