CREATE DATABASE IF NOT EXISTS e_com;
USE e_com;

CREATE TABLE categories (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL
);

CREATE TABLE roles (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL
);

CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    is_active BOOLEAN,
    created_at DATETIME,
    date_of_birth DATETIME,
    role_id BIGINT,
    updated_at DATETIME,
    phone_number VARCHAR(10) NOT NULL,
    fullname VARCHAR(100),
    address VARCHAR(200),
    password VARCHAR(200) NOT NULL,
    CONSTRAINT fk_user_role FOREIGN KEY (role_id) REFERENCES roles(id)
);

CREATE TABLE products (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    price FLOAT,
    category_id BIGINT,
    created_at DATETIME,
    updated_at DATETIME,
    thumbnail VARCHAR(300),
    name VARCHAR(350) NOT NULL,
    description VARCHAR(255),
    CONSTRAINT fk_product_category FOREIGN KEY (category_id) REFERENCES categories(id)
);

CREATE TABLE product_variants (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    stock INT,
    product_id BIGINT,
    variant VARCHAR(255),
    CONSTRAINT fk_variant_product FOREIGN KEY (product_id) REFERENCES products(id)
);

CREATE TABLE product_images (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    product_id BIGINT,
    image_url VARCHAR(300),
    CONSTRAINT fk_image_product FOREIGN KEY (product_id) REFERENCES products(id)
);

CREATE TABLE orders (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    active BOOLEAN,
    order_date DATE,
    shipping_date DATE,
    total_money FLOAT,
    user_id BIGINT,
    email VARCHAR(100),
    fullname VARCHAR(100),
    note VARCHAR(100),
    phone_number VARCHAR(100) NOT NULL,
    payment_method VARCHAR(255),
    shipping_address VARCHAR(255),
    shipping_method VARCHAR(255),
    status VARCHAR(255),
    tracking_number VARCHAR(255),
    vnp_txn_ref VARCHAR(255),
    CONSTRAINT fk_order_user FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE order_details (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    number_of_products INT NOT NULL,
    price FLOAT NOT NULL,
    total_money FLOAT NOT NULL,
    order_id BIGINT,
    variant_id BIGINT,
    CONSTRAINT fk_orderdetail_order FOREIGN KEY (order_id) REFERENCES orders(id),
    CONSTRAINT fk_orderdetail_variant FOREIGN KEY (variant_id) REFERENCES product_variants(id)
);

CREATE TABLE review_of_user (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    rating INT NOT NULL,
    product_id BIGINT,
    user_id BIGINT,
    detail_review VARCHAR(255) NOT NULL,
    CONSTRAINT fk_review_product FOREIGN KEY (product_id) REFERENCES products(id),
    CONSTRAINT fk_review_user FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE tokens (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    expired BOOLEAN NOT NULL,
    revoked BOOLEAN NOT NULL,
    expiration_date DATETIME,
    user_id BIGINT,
    token_type VARCHAR(50),
    token VARCHAR(255),
    CONSTRAINT fk_token_user FOREIGN KEY (user_id) REFERENCES users(id)
);
