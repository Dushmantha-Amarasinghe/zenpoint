CREATE DATABASE IF NOT EXISTS `zenpoint` DEFAULT CHARACTER SET utf8mb4;
USE `zenpoint`;
SET FOREIGN_KEY_CHECKS=0;

CREATE TABLE `bill_items` (
  `bill_item_id` int NOT NULL AUTO_INCREMENT,
  `qty` int NOT NULL,
  `stock_stock_id` int NOT NULL,
  `bill_receipts_invoice_id` varchar(45) NOT NULL,
  PRIMARY KEY (`bill_item_id`),
  KEY `fk_bill_items_stock1_idx` (`stock_stock_id`),
  KEY `fk_bill_items_bill_receipts1_idx` (`bill_receipts_invoice_id`),
  CONSTRAINT `fk_bill_items_bill_receipts1` FOREIGN KEY (`bill_receipts_invoice_id`) REFERENCES `bill_receipts` (`invoice_id`),
  CONSTRAINT `fk_bill_items_stock1` FOREIGN KEY (`stock_stock_id`) REFERENCES `stock` (`stock_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE `bill_receipts` (
  `invoice_id` varchar(45) NOT NULL,
  `bill_created_date` datetime NOT NULL,
  `user_user_id` int NOT NULL,
  `pay_amount` double NOT NULL,
  PRIMARY KEY (`invoice_id`),
  KEY `fk_bill_receipts_user1_idx` (`user_user_id`),
  CONSTRAINT `fk_bill_receipts_user1` FOREIGN KEY (`user_user_id`) REFERENCES `user` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE `brand` (
  `brand_id` int NOT NULL AUTO_INCREMENT,
  `brand_name` varchar(45) DEFAULT NULL,
  PRIMARY KEY (`brand_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE `category` (
  `cat_id` int NOT NULL AUTO_INCREMENT,
  `cat_name` varchar(45) NOT NULL,
  PRIMARY KEY (`cat_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE `password_reset` (
  `reset_id` int NOT NULL AUTO_INCREMENT,
  `reason` varchar(200) NOT NULL,
  `reset_date` datetime NOT NULL,
  `user_user_id` int NOT NULL,
  PRIMARY KEY (`reset_id`),
  KEY `fk_password_reset_user1_idx` (`user_user_id`),
  CONSTRAINT `fk_password_reset_user1` FOREIGN KEY (`user_user_id`) REFERENCES `user` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE `product` (
  `product_id` int NOT NULL AUTO_INCREMENT,
  `p_name` varchar(45) NOT NULL,
  `brand_brand_id` int NOT NULL,
  `category_cat_id` int NOT NULL,
  `status_status_id` int NOT NULL,
  PRIMARY KEY (`product_id`),
  KEY `fk_product_brand_idx` (`brand_brand_id`),
  KEY `fk_product_category1_idx` (`category_cat_id`),
  KEY `fk_product_status1_idx` (`status_status_id`),
  CONSTRAINT `fk_product_brand` FOREIGN KEY (`brand_brand_id`) REFERENCES `brand` (`brand_id`),
  CONSTRAINT `fk_product_category1` FOREIGN KEY (`category_cat_id`) REFERENCES `category` (`cat_id`),
  CONSTRAINT `fk_product_status1` FOREIGN KEY (`status_status_id`) REFERENCES `status` (`status_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE `role` (
  `role_id` int NOT NULL AUTO_INCREMENT,
  `role_name` varchar(45) NOT NULL,
  PRIMARY KEY (`role_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE `status` (
  `status_id` int NOT NULL AUTO_INCREMENT,
  `status` varchar(45) NOT NULL,
  PRIMARY KEY (`status_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE `stock` (
  `stock_id` int NOT NULL AUTO_INCREMENT,
  `barcode` varchar(45) NOT NULL,
  `buy_price` double NOT NULL,
  `sell_price` double NOT NULL,
  `qty` int NOT NULL,
  `created_date` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `product_product_id` int NOT NULL,
  `suppliers_supplier_id` int NOT NULL,
  `status_status_id` int NOT NULL,
  PRIMARY KEY (`stock_id`),
  KEY `fk_stock_product1_idx` (`product_product_id`),
  KEY `fk_stock_suppliers1_idx` (`suppliers_supplier_id`),
  KEY `fk_stock_status1_idx` (`status_status_id`),
  CONSTRAINT `fk_stock_product1` FOREIGN KEY (`product_product_id`) REFERENCES `product` (`product_id`),
  CONSTRAINT `fk_stock_status1` FOREIGN KEY (`status_status_id`) REFERENCES `status` (`status_id`),
  CONSTRAINT `fk_stock_suppliers1` FOREIGN KEY (`suppliers_supplier_id`) REFERENCES `suppliers` (`supplier_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE `suppliers` (
  `supplier_id` int NOT NULL AUTO_INCREMENT,
  `s_name` varchar(45) NOT NULL,
  `mobile` varchar(10) NOT NULL,
  `email` varchar(100) NOT NULL,
  `status_status_id` int NOT NULL,
  PRIMARY KEY (`supplier_id`),
  KEY `fk_suppliers_status1_idx` (`status_status_id`),
  CONSTRAINT `fk_suppliers_status1` FOREIGN KEY (`status_status_id`) REFERENCES `status` (`status_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE `user` (
  `user_id` int NOT NULL AUTO_INCREMENT,
  `u_name` varchar(45) NOT NULL,
  `email` varchar(100) NOT NULL,
  `password` varchar(255) NOT NULL,
  `mobile` varchar(10) NOT NULL,
  `status_status_id` int NOT NULL,
  `role_role_id` int NOT NULL,
  PRIMARY KEY (`user_id`),
  KEY `fk_user_status1_idx` (`status_status_id`),
  KEY `fk_user_role1_idx` (`role_role_id`),
  CONSTRAINT `fk_user_role1` FOREIGN KEY (`role_role_id`) REFERENCES `role` (`role_id`),
  CONSTRAINT `fk_user_status1` FOREIGN KEY (`status_status_id`) REFERENCES `status` (`status_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

SET FOREIGN_KEY_CHECKS=1;
