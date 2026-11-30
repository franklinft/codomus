DELETE FROM visitor_invitations;

ALTER TABLE visitor_invitations
    ADD COLUMN person_id VARCHAR(255) NOT NULL;
