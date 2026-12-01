CREATE DATABASE IF NOT EXISTS shopping_lab CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE shopping_lab;
CREATE TABLE IF NOT EXISTS books (id INT PRIMARY KEY AUTO_INCREMENT, title VARCHAR(120) NOT NULL, author VARCHAR(80) NOT NULL, price DECIMAL(10,2) NOT NULL);
INSERT INTO books (id,title,author,price) VALUES (1,'Java Web程序设计','李明',49.80),(2,'数据库系统原理','王珊',55.00),(3,'算法与数据结构','张伟',39.90) ON DUPLICATE KEY UPDATE title=VALUES(title), author=VALUES(author), price=VALUES(price);
