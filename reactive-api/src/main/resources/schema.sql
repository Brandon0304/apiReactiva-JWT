-- Crear base de datos
CREATE DATABASE reactive_api_db;

-- Usar la base de datos
\c reactive_api_db;

-- Crear tabla products
CREATE TABLE IF NOT EXISTS products (
                                        id BIGSERIAL PRIMARY KEY,
                                        name VARCHAR(255) NOT NULL,
    description TEXT,
    price DECIMAL(10,2) NOT NULL,
    stock INTEGER NOT NULL DEFAULT 0,
    category VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
    );

-- Insertar datos de ejemplo
INSERT INTO products (name, description, price, stock, category) VALUES
                                                                     ('Laptop Dell XPS 13', 'Ultrabook potente y ligero', 1299.99, 10, 'Electronics'),
                                                                     ('iPhone 14', 'Smartphone de última generación', 999.99, 25, 'Electronics'),
                                                                     ('Mesa de Oficina', 'Mesa ergonómica para oficina', 299.99, 5, 'Furniture'),
                                                                     ('Silla Gaming', 'Silla cómoda para gaming', 199.99, 15, 'Furniture'),
                                                                     ('Libro Java Spring', 'Guía completa de Spring Framework', 49.99, 100, 'Books');

-- Crear índices para mejorar performance
CREATE INDEX idx_products_category ON products(category);
CREATE INDEX idx_products_price ON products(price);