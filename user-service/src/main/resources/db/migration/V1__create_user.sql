CREATE TABLE `user` (
    id                      BINARY(16)      NOT NULL,
    first_name              VARCHAR(255)    NOT NULL,
    last_name               VARCHAR(255)    NOT NULL,
    email                   VARCHAR(255)    NOT NULL,
    address                 VARCHAR(255)    NOT NULL,
    alerting                BOOLEAN         NOT NULL DEFAULT FALSE,
    energy_alert_threshold  DECIMAL(10, 2)  NOT NULL DEFAULT 0.00,
    created_at              DATETIME(6)     NOT NULL,
    updated_at              DATETIME(6),

    PRIMARY KEY (id),
    CONSTRAINT uk_user_email UNIQUE (email)
);
