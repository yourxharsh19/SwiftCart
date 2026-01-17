-- init.sql
CREATE TABLE IF NOT EXISTS users (
id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    name VARCHAR(100) NOT NULL,
    password VARCHAR(255) NOT NULL,
    email VARCHAR(100) UNIQUE,
    phone VARCHAR(15) UNIQUE,
    address TEXT,
    role VARCHAR(20) DEFAULT 'USER',
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
    );

-- Insert 5 dummy users
INSERT INTO users (name, password, email, phone, address, role)
VALUES
    ('Harshdeep Singh', 'Secure@123', 'harsh@example.com', '9876543210', 'Noida, India', 'ADMIN'),
    ('Admin Kumar', 'Admin@123', 'admin@example.com', '9998887777', 'Delhi, India', 'ADMIN'),
    ('Riya Sharma', 'Riya@123', 'riya@example.com', '8887776666', 'Gurgaon, India', 'USER'),
    ('Amit Singh', 'Amit@123', 'amit@example.com', '7776665555', 'Pune, India', 'USER'),
    ('Sneha Verma', 'Sneha@123', 'sneha@example.com', '6665554444', 'Mumbai, India', 'USER');
