CREATE TABLE user_devices (
    id                CHAR(36)        NOT NULL,
    user_id           CHAR(36)        NOT NULL,
    device_id         VARCHAR(255)    NOT NULL,
    ip_address        VARCHAR(45)     NOT NULL,
    is_trusted        TINYINT(1)      NOT NULL DEFAULT 0,
    last_seen_at      DATETIME        NOT NULL,
    PRIMARY KEY (id),
    KEY idx_user_devices_user (user_id),
    KEY idx_user_devices_device (device_id),
    CONSTRAINT fk_user_devices_user
        FOREIGN KEY (user_id) REFERENCES users (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
