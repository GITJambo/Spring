CREATE TABLE IF NOT EXISTS `person` (
                                        `id` bigint NOT NULL AUTO_INCREMENT,
                                        `address` varchar(100) NOT NULL,
    `gender` varchar(20) NOT NULL,
    `name` varchar(80) NOT NULL,
    `sur_name_teste_db` varchar(80) NOT NULL,
    `birthday` datetime(6) DEFAULT NULL,
    PRIMARY KEY (`id`)
    ) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;