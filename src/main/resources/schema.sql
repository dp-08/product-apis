CREATE TABLE IF NOT EXISTS brands (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    year_founded INT,
    address_street VARCHAR(255),
    address_city VARCHAR(255),
    address_state VARCHAR(255),
    address_postal_code VARCHAR(255),
    address_country VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS products (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    product_id VARCHAR(255) NOT NULL,
    product_name VARCHAR(255) NOT NULL,
    brand_name VARCHAR(255) NOT NULL,
    category_name VARCHAR(255),
    description_text VARCHAR(2000),
    price DOUBLE,
    currency VARCHAR(10),
    processor VARCHAR(255),
    memory VARCHAR(255),
    release_date VARCHAR(255),
    average_rating DOUBLE,
    rating_count INT
);