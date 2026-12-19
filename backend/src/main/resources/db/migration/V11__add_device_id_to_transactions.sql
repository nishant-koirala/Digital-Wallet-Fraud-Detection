ALTER TABLE transactions
    ADD COLUMN device_id VARCHAR(255) NULL,
    ADD COLUMN ip_address VARCHAR(45) NULL;
