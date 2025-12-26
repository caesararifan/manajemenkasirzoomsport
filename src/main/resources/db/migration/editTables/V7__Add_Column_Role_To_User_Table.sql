ALTER TABLE users
ADD COLUMN role ENUM('Admin', 'Kasir', 'Owner') NOT NULL DEFAULT 'Kasir';