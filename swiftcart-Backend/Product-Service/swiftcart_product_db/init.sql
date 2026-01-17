-- Create products table
CREATE TABLE IF NOT EXISTS products (
 id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    name VARCHAR(255) NOT NULL,
    slug VARCHAR(255),
    brand VARCHAR(100),
    description TEXT,
    price DECIMAL(10,2),
    rating DECIMAL(3,2),
    rating_count INT,
    is_featured BOOLEAN,
    created_at TIMESTAMP DEFAULT NOW(),
    stock INT
    );

-- Create table for product images
CREATE TABLE IF NOT EXISTS product_images (
product_id UUID REFERENCES products(id) ON DELETE CASCADE,
    image_url TEXT
    );

-- Insert 5 sample products
INSERT INTO products (name, slug, brand, description, price, rating, rating_count, is_featured, stock)
VALUES
    ('Laptop Pro', 'laptop-pro', 'TechBrand', 'High-end laptop', 1500.00, 4.5, 10, true, 50),
    ('Wireless Mouse', 'wireless-mouse', 'MouseBrand', 'Ergonomic wireless mouse', 25.50, 4.2, 15, false, 200),
    ('Mechanical Keyboard', 'mechanical-keyboard', 'KeyBrand', 'RGB mechanical keyboard', 75.99, 4.8, 8, true, 100),
    ('Smartphone X', 'smartphone-x', 'PhoneBrand', 'Latest smartphone with OLED display', 999.99, 4.6, 20, true, 30),
    ('Noise Cancelling Headphones', 'nc-headphones', 'AudioBrand', 'Over-ear noise cancelling headphones', 199.99, 4.7, 12, false, 80);

-- Insert sample images for products
INSERT INTO product_images (product_id, image_url)
VALUES
    ((SELECT id FROM products WHERE name='Laptop Pro'), 'https://example.com/laptop1.png'),
    ((SELECT id FROM products WHERE name='Laptop Pro'), 'https://example.com/laptop2.png'),
    ((SELECT id FROM products WHERE name='Wireless Mouse'), 'https://example.com/mouse1.png'),
    ((SELECT id FROM products WHERE name='Mechanical Keyboard'), 'https://example.com/keyboard1.png'),
    ((SELECT id FROM products WHERE name='Smartphone X'), 'https://example.com/phone1.png');
