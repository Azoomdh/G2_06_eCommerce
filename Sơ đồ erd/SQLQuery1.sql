CREATE SCHEMA e_com;
GO

CREATE TABLE e_com.categories (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    name NVARCHAR(255) NOT NULL
);

CREATE TABLE e_com.orders (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    active BIT,
    order_date DATE,
    shipping_date DATE,
    total_money FLOAT,
    user_id BIGINT,
    email NVARCHAR(100),
    fullname NVARCHAR(100),
    note NVARCHAR(100),
    phone_number NVARCHAR(100) NOT NULL,
    payment_method NVARCHAR(255),
    shipping_address NVARCHAR(255),
    shipping_method NVARCHAR(255),
    status NVARCHAR(255),
    tracking_number NVARCHAR(255),
    vnp_txn_ref NVARCHAR(255)
);

CREATE TABLE e_com.order_details (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    number_of_products INT NOT NULL,
    price FLOAT NOT NULL,
    total_money FLOAT NOT NULL,
    order_id BIGINT,
    variant_id BIGINT
);

CREATE TABLE e_com.product_images (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    product_id BIGINT,
    image_url NVARCHAR(300)
);

CREATE TABLE e_com.product_variants (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    stock INT,
    product_id BIGINT,
    variant NVARCHAR(255)
);

CREATE TABLE e_com.products (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    price FLOAT,
    category_id BIGINT,
    created_at DATETIME2,
    updated_at DATETIME2,
    thumbnail NVARCHAR(300),
    name NVARCHAR(350) NOT NULL,
    description NVARCHAR(255)
);

CREATE TABLE e_com.review_of_user (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    rating INT NOT NULL,
    product_id BIGINT,
    user_id BIGINT,
    detail_review NVARCHAR(255) NOT NULL
);

CREATE TABLE e_com.roles (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    name NVARCHAR(255) NOT NULL
);

CREATE TABLE e_com.users (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    is_active BIT,
    created_at DATETIME2,
    date_of_birth DATETIME2,
    role_id BIGINT,
    updated_at DATETIME2,
    phone_number NVARCHAR(10) NOT NULL,
    fullname NVARCHAR(100),
    address NVARCHAR(200),
    password NVARCHAR(200) NOT NULL
);

CREATE TABLE e_com.tokens (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    expired BIT NOT NULL,
    revoked BIT NOT NULL,
    expiration_date DATETIME2,
    user_id BIGINT,
    token_type NVARCHAR(50),
    token NVARCHAR(255)
);

ALTER TABLE e_com.order_details
    ADD CONSTRAINT FK_order_variant FOREIGN KEY (variant_id) REFERENCES e_com.product_variants(id),
        CONSTRAINT FK_order_order FOREIGN KEY (order_id) REFERENCES e_com.orders(id);

ALTER TABLE e_com.orders
    ADD CONSTRAINT FK_order_user FOREIGN KEY (user_id) REFERENCES e_com.users(id);

ALTER TABLE e_com.product_images
    ADD CONSTRAINT FK_image_product FOREIGN KEY (product_id) REFERENCES e_com.products(id);

ALTER TABLE e_com.product_variants
    ADD CONSTRAINT FK_variant_product FOREIGN KEY (product_id) REFERENCES e_com.products(id);

ALTER TABLE e_com.products
    ADD CONSTRAINT FK_product_category FOREIGN KEY (category_id) REFERENCES e_com.categories(id);

ALTER TABLE e_com.review_of_user
    ADD CONSTRAINT FK_review_product FOREIGN KEY (product_id) REFERENCES e_com.products(id),
        CONSTRAINT FK_review_user FOREIGN KEY (user_id) REFERENCES e_com.users(id);

ALTER TABLE e_com.tokens
    ADD CONSTRAINT FK_token_user FOREIGN KEY (user_id) REFERENCES e_com.users(id);

ALTER TABLE e_com.users
    ADD CONSTRAINT FK_user_role FOREIGN KEY (role_id) REFERENCES e_com.roles(id);
GO
