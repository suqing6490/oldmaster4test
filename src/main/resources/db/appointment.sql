CREATE TABLE IF NOT EXISTS `appointment` (
  `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
  `usr_id` BIGINT,
  `usr_name` VARCHAR(50),
  `symptom` VARCHAR(255),
  `status` VARCHAR(20),
  `doctor_id` BIGINT,
  `doctor_name` VARCHAR(50),
  `diagnosis` VARCHAR(255),
  `warning` VARCHAR(255),
  `diseases` VARCHAR(255),
  `symptoms` VARCHAR(255),
  `create_time` DATETIME,
  `handle_time` DATETIME
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4; 