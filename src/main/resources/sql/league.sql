SET FOREIGN_KEY_CHECKS = 0;
SET NAMES utf8mb4;
-- squad DDL
CREATE TABLE `squad` (`Id` BIGINT(20) NOT NULL AUTO_INCREMENT Comment "小组编号",
`name` VARCHAR(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL Comment "小组名称",
`num` INT(11) NOT NULL DEFAULT 0 Comment "成员数量",
`integral` INT(11) NOT NULL DEFAULT 0 Comment "积分",
`slogan` VARCHAR(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL Comment "口号",
PRIMARY KEY (`Id`)) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci AUTO_INCREMENT = 7 ROW_FORMAT = Dynamic COMMENT = "小组表";
-- user DDL
CREATE TABLE `user` (`Id` BIGINT(20) NOT NULL AUTO_INCREMENT Comment "人员编号",
`nick_name` VARCHAR(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL Comment "名称",
`Gender` VARCHAR(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL Comment "性别",
`Age` INT(11) NOT NULL Comment "年龄",
`Squad_id` BIGINT(20) NOT NULL Comment "小组编号",
INDEX `Squad_id`(`Squad_id` ASC) USING BTREE,
PRIMARY KEY (`Id`)) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci AUTO_INCREMENT = 39 ROW_FORMAT = Dynamic COMMENT = "人员表";
-- user Indexes
ALTER TABLE `user` 
 ADD CONSTRAINT `user_ibfk_1` FOREIGN KEY (`Squad_id`) REFERENCES `squad` (`Id`) ON DELETE CASCADE ON UPDATE CASCADE;
-- squad DML
INSERT INTO `squad` (`Id`,`name`,`num`,`integral`,`slogan`) VALUES (1,'研发先锋队',5,120,'代码改变世界'),(2,'市场开拓组',8,95,'客户至上，服务第一'),(3,'设计创意团',3,80,'设计点亮生活'),(6,'灵感爆棚团',3,80,'灵感点亮生活');
-- user DML
INSERT INTO `user` (`Id`,`nick_name`,`Gender`,`Age`,`Squad_id`) VALUES (19,'张三','男',28,1),(21,'王五','男',30,2),(22,'赵六','女',27,2),(23,'钱七','男',26,3),(24,'孙八','女',24,3),(35,'wq','男',17,6),(38,'12','女',21,6);
SET FOREIGN_KEY_CHECKS = 1;
