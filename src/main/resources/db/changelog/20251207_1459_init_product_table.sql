CREATE SCHEMA x6_product;

CREATE TABLE x6_product.product (
    id      SERIAL PRIMARY KEY,
	article VARCHAR UNIQUE NOT NULL CHECK (LENGTH(TRIM(article)) > 0),
    name    VARCHAR        NOT NULL CHECK (LENGTH(TRIM(name)) > 0),
    price   NUMERIC(15,2)  NOT NULL CHECK (price > 0),
    length  INTEGER            NULL CHECK (length IS NULL OR length > 0),
    width   INTEGER            NULL CHECK (width IS NULL OR width > 0),
    height  INTEGER            NULL CHECK (height IS NULL OR height > 0),
    weight  INTEGER            NULL CHECK (weight IS NULL OR weight > 0)
);
