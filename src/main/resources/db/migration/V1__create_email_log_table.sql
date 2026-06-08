CREATE TABLE email_logs (
    id               BIGSERIAL       NOT NULL,
    from_address     VARCHAR(255)    NOT NULL,
    to_address       VARCHAR(255)    NOT NULL,
    subject          VARCHAR(255)    NOT NULL,
    text             TEXT,
    sent_at          TIMESTAMPTZ     NOT NULL DEFAULT NOW(),
    borrowing_id     BIGINT          NOT NULL,
    book_id          BIGINT          NOT NULL,
    borrower_id      BIGINT          NOT NULL,

    CONSTRAINT pk_email_logs PRIMARY KEY (id),
    CONSTRAINT fk_email_logs_borrowings
        FOREIGN KEY (borrowing_id)
            REFERENCES borrowings(id)
            ON DELETE RESTRICT,
    CONSTRAINT fk_email_logs_books
        FOREIGN KEY (book_id)
            REFERENCES books(id)
            ON DELETE RESTRICT,
    CONSTRAINT fk_email_logs_borrowers
        FOREIGN KEY (borrower_id)
            REFERENCES borrowers(id)
            ON DELETE RESTRICT
);