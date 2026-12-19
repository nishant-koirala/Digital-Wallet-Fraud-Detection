CREATE TABLE kyc_documents (
    id                CHAR(36)        NOT NULL,
    user_id           CHAR(36)        NOT NULL,
    document_type     VARCHAR(50)     NOT NULL,
    document_number   VARCHAR(100)    NOT NULL,
    front_image_url   VARCHAR(500)    NULL,
    back_image_url    VARCHAR(500)    NULL,
    status            VARCHAR(20)     NOT NULL DEFAULT 'PENDING',
    created_at        DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at        DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    CONSTRAINT fk_kyc_user
        FOREIGN KEY (user_id) REFERENCES users (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
