CREATE TABLE IF NOT EXISTS `cards` (
    `card_id` bigint NOT NULL AUTO_INCREMENT,
    `phone_number` varchar(15) NOT NULL,
    `card_number` varchar(100) NOT NULL unique,
    `card_type` varchar(100) NOT NULL,
    `total_limit` DECIMAL(15, 4) NOT NULL,
    `amount_used` DECIMAL(15, 4) NOT NULL,
    `available_amount` DECIMAL(15, 4) NOT NULL,
    `created_at` TIMESTAMP NOT NULL,
    `created_by` varchar(20) NOT NULL,
    `updated_at` TIMESTAMP DEFAULT NULL,
    `updated_by` varchar(20) DEFAULT NULL,
    PRIMARY KEY (`card_id`)
    );