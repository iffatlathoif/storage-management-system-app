CREATE DATABASE pgd;
USE pgd;

-- Pedagang
CREATE TABLE merchants
(
    id         CHAR(36) PRIMARY KEY,
    name       VARCHAR(100) NOT NULL,
    phone      VARCHAR(20) UNIQUE,
    created_at TIMESTAMP    NOT NULL
) ENGINE InnoDB;

-- Gerobak
CREATE TABLE stalls
(
    id          CHAR(36) PRIMARY KEY,
    merchant_id CHAR(36)     NOT NULL,
    name        VARCHAR(100) NOT NULL,
    size        ENUM ('SMALL','LARGE'),
    created_at  TIMESTAMP    NOT NULL,
    FOREIGN KEY (merchant_id) REFERENCES merchants (id)
) ENGINE InnoDB;

-- Lokasi Penitipan
CREATE TABLE storage_locations
(
    id         CHAR(36) PRIMARY KEY,
    name       VARCHAR(100) NOT NULL,
    capacity   INT          NOT NULL,
    open_time  TIME         NOT NULL,
    close_time TIME         NOT NULL,
    created_at TIMESTAMP    NOT NULL
) ENGINE InnoDB;

-- Transaksi Penitipan
CREATE TABLE storage_transactions
(
    id                  CHAR(36) PRIMARY KEY,
    stall_id            CHAR(36)       NOT NULL,
    storage_location_id CHAR(36)       NOT NULL,
    start_date          DATE           NOT NULL,
    end_date            DATE           NOT NULL,
    monthly_price       DECIMAL(10, 2) NOT NULL,
    total_price         DECIMAL(10, 2) NOT NULL,
    status              enum ('PENDING','PAID','FAILED'),
    created_at          TIMESTAMP      NOT NULL,
    FOREIGN KEY (stall_id) REFERENCES stalls (id),
    FOREIGN KEY (storage_location_id) REFERENCES storage_locations (id),
    CONSTRAINT unique_stall_overlap UNIQUE (stall_id, start_date, end_date)
) ENGINE InnoDB;

-- Pembayaran
CREATE TABLE payments
(
    id                      CHAR(36) PRIMARY KEY,
    storage_transactions_id CHAR(36)       NOT NULL,
    amount                  DECIMAL(10, 2) NOT NULL,
    payment_date            TIMESTAMP,
#     status                  enum ('PENDING','LUNAS','GAGAL'),
    status                  enum ('PENDING','PAID','FAILED'),
#     payment_method          enum ('TUNAI','QRIS','TRANSFER'),
    payment_method          enum ('CASH','QRIS','TRANSFER') DEFAULT NULL,
    created_at              TIMESTAMP      NOT NULL,
    FOREIGN KEY (storage_transactions_id) REFERENCES storage_transactions (id)
#     CONSTRAINT unique_payment_per_transaction UNIQUE (storage_transactions_id)
);

-- Admin
CREATE TABLE admins
(
    id       CHAR(36) PRIMARY KEY,
    username VARCHAR(50)  NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role     VARCHAR(15)  NOT NULL
);

