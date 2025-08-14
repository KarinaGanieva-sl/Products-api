CREATE TABLE products (
    sku VARCHAR(255) PRIMARY KEY,
    price DOUBLE NOT NULL,
    description VARCHAR(500),
    category VARCHAR(50) NOT NULL
);
