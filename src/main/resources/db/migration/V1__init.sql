CREATE TABLE categories (
                            id          bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                            uuid        uuid         NOT NULL,
                            name        varchar(100) NOT NULL,
                            slug        varchar(120) NOT NULL UNIQUE,
                            created_at  timestamptz  NOT NULL DEFAULT now(),
                            created_by  varchar(100) NOT NULL DEFAULT 'system',
                            updated_at  timestamptz  NOT NULL DEFAULT now(),
                            updated_by  varchar(100) NOT NULL DEFAULT 'system',
                            version     bigint       NOT NULL DEFAULT 0
);
CREATE INDEX idx_categories_uuid ON categories USING hash (uuid);

CREATE TABLE products (
                          id           bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                          uuid         uuid         NOT NULL,
                          sku          varchar(50)  NOT NULL UNIQUE,
                          name         varchar(200) NOT NULL,
                          description  text,
                          price        bigint       NOT NULL CHECK (price >= 0),
                          currency     varchar(3)   NOT NULL DEFAULT 'IDR',
                          status       varchar(20)  NOT NULL DEFAULT 'ACTIVE' CHECK (status IN ('ACTIVE', 'INACTIVE')),
                          category_id  bigint REFERENCES categories(id),
                          created_at   timestamptz  NOT NULL DEFAULT now(),
                          created_by   varchar(100) NOT NULL DEFAULT 'system',
                          updated_at   timestamptz  NOT NULL DEFAULT now(),
                          updated_by   varchar(100) NOT NULL DEFAULT 'system',
                          version      bigint       NOT NULL DEFAULT 0
);
CREATE INDEX idx_products_uuid     ON products USING hash (uuid);
CREATE INDEX idx_products_category ON products(category_id);
CREATE INDEX idx_products_status   ON products(status);