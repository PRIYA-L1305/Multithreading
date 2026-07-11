-- 1. CREATE CATEGORY TABLE
CREATE TABLE category (
      id INT PRIMARY KEY,
      name VARCHAR(100) NOT NULL,
      type VARCHAR(50) NOT NULL,
      status VARCHAR(20) NOT NULL
);

-- 2. CREATE PRODUCT TABLE
CREATE TABLE product (
     id INT PRIMARY KEY,
     category_id INT NOT NULL,
     name VARCHAR(150) NOT NULL,
     description TEXT,
     status VARCHAR(20) NOT NULL,
     FOREIGN KEY (category_id) REFERENCES category(id)
);

-- 3. CREATE INVENTORY TABLE
CREATE TABLE inventory (
       id INT PRIMARY KEY,
       product_id INT NOT NULL,
       warehouse_id VARCHAR(50) NOT NULL,
       available_quantity INT NOT NULL DEFAULT 0,
       reserved_quantity INT NOT NULL DEFAULT 0,
       status VARCHAR(20) NOT NULL,
       FOREIGN KEY (product_id) REFERENCES product(id)
);

-- 4. CREATE PRICE TABLE
CREATE TABLE price (
       product_id INT NOT NULL,
       price DECIMAL(10, 2) NOT NULL,
       validfrom DATE NOT NULL,
       validto DATE NOT NULL,
       status VARCHAR(20) NOT NULL,
       PRIMARY KEY (product_id, validfrom), -- Composite key handles historical price changes
       FOREIGN KEY (product_id) REFERENCES product(id)
);

-- 1. POPULATE CATEGORY TABLE
-- Columns: id, name, type, status
INSERT INTO category (id, name, type, status) VALUES
                      (1, 'Electronics', 'Physical', 'ACTIVE'),
                      (2, 'Apparel', 'Physical', 'ACTIVE'),
                      (3, 'Home Appliances', 'Physical', 'ACTIVE'),
                      (4, 'Fitness Equipment', 'Physical', 'ACTIVE'),
                      (5, 'E-Books', 'Digital', 'INACTIVE');

-- 2. POPULATE PRODUCT TABLE
-- Columns: id, category_id, name, description, status
INSERT INTO product (id, category_id, name, description, status) VALUES
                 (101, 1, 'Noise-Canceling Headphones', 'Over-ear wireless Bluetooth headphones', 'ACTIVE'),
                 (102, 1, '27-inch 4K Monitor', 'IPS panel monitor with HDMI and USB-C', 'ACTIVE'),
                 (103, 2, 'Men''s Denim Jacket', 'Classic blue cotton denim jacket', 'ACTIVE'),
                 (104, 2, 'Women''s Running Shoes', 'Lightweight breathable mesh sneakers', 'ACTIVE'),
                 (105, 3, 'High-Speed Blender', '1200W professional kitchen blender', 'ACTIVE'),
                 (106, 3, 'Espresso Coffee Maker', '15-bar pump espresso machine', 'ACTIVE'),
                 (107, 4, 'Eco-Friendly Yoga Mat', '6mm thick non-slip TPE exercise mat', 'ACTIVE'),
                 (108, 4, 'Adjustable Dumbbells', 'Pair of adjustable weights up to 24kg', 'ACTIVE'),
                 (109, 5, 'Java Programming Guide', 'Beginner to advanced Java textbook', 'INACTIVE'),
                 (110, 5, 'Vegan Cookbook', '100 plant-based everyday recipes', 'INACTIVE');

-- 3. POPULATE INVENTORY TABLE
-- Columns: id, product_id, warehouse_id, available_quantity, reserved_quantity, status
INSERT INTO inventory (id, product_id, warehouse_id, available_quantity, reserved_quantity, status) VALUES
                    (501, 101, 'WH-EAST-01', 120, 15, 'IN_STOCK'),
                    (502, 102, 'WH-EAST-01', 14, 3, 'IN_STOCK'),
                    (503, 103, 'WH-WEST-02', 85, 0, 'IN_STOCK'),
                    (504, 104, 'WH-WEST-02', 0, 0, 'OUT_OF_STOCK'),
                    (505, 105, 'WH-CENT-03', 210, 45, 'IN_STOCK'),
                    (506, 106, 'WH-CENT-03', 2, 6, 'LOW_STOCK'),
                    (507, 107, 'WH-EAST-01', 500, 22, 'IN_STOCK'),
                    (508, 108, 'WH-WEST-02', 45, 12, 'IN_STOCK'),
                    (509, 109, 'WH-DIGI-04', 0, 0, 'DISCONTINUED'),
                    (510, 110, 'WH-DIGI-04', 0, 0, 'DISCONTINUED');

-- 4. POPULATE PRICE TABLE
-- Columns: product_id, price, validfrom, validto, status
INSERT INTO price (product_id, price, validfrom, validto, status) VALUES
              (101, 89.99, '2026-01-01', '2026-12-31', 'ACTIVE'),
              (102, 349.99, '2026-01-01', '2026-12-31', 'ACTIVE'),
              (103, 65.00, '2026-03-01', '2026-06-30', 'EXPIRED'),
              (104, 120.00, '2026-01-01', '2026-12-31', 'ACTIVE'),
              (105, 45.50, '2026-01-01', '2026-12-31', 'ACTIVE'),
              (106, 189.99, '2026-05-01', '2026-05-31', 'EXPIRED'),
              (107, 29.99, '2026-01-01', '2026-12-31', 'ACTIVE'),
              (108, 249.00, '2026-01-01', '2026-12-31', 'ACTIVE'),
              (109, 49.99, '2024-01-01', '2025-01-01', 'ARCHIVED'),
              (110, 24.95, '2024-01-01', '2025-01-01', 'ARCHIVED');
