-- MySQL dump 10.13  Distrib 8.0.34, for Win64 (x86_64)
--
-- Host: localhost    Database: ebook_mall
-- ------------------------------------------------------
-- Server version	8.0.34

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Dumping data for table `books`
--

LOCK TABLES `books` WRITE;
/*!40000 ALTER TABLE `books` DISABLE KEYS */;
INSERT INTO `books` VALUES (1,'深入理解Java虚拟机','99.00','/img/java_vm.jpg',77),(2,'Spring Boot实战','89.00','/img/spring_boot.jpg',59),(3,'MyBatis-Plus从入门到精通','79.00','/img/mybatis_plus.jpg',44),(4,'三体：黑暗森林','68.00','/img/santi_2.jpg',150),(5,'三体：死神永生','72.00','/img/santi_3.jpg',120),(6,'三体：地球往事','65.00','/img/santi_1.jpg',130),(7,'经济学原理（微观）','88.00','/img/econ_micro.jpg',90),(8,'经济学原理（宏观）','86.00','/img/econ_macro.jpg',85),(10,'未来简史','62.00','/img/future_history.jpg',180),(11,'设计模式之禅','75.00','/img/design_pattern.jpg',50),(12,'深入理解计算机系统','120.00','/img/csapp.jpg',39),(13,'算法导论','110.00','/img/algorithms.jpg',34),(14,'计算机网络：自顶向下','95.00','/img/computer_network.jpg',55),(15,'数据库系统概论','78.00','/img/database.jpg',70);
/*!40000 ALTER TABLE `books` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping data for table `items`
--

LOCK TABLES `items` WRITE;
/*!40000 ALTER TABLE `items` DISABLE KEYS */;
INSERT INTO `items` VALUES (1,1,1,'2026-01-15 10:30:00',1,'99.00','99.00'),(2,1,4,'2026-01-15 10:30:00',1,'68.00','68.00'),(3,1,7,'2026-01-15 10:30:00',1,'88.00','88.00'),(4,1,11,'2026-01-15 10:30:00',1,'75.00','75.00'),(5,2,2,'2026-02-20 14:20:00',1,'89.00','89.00'),(6,2,5,'2026-02-20 14:20:00',1,'72.00','72.00'),(8,3,1,'2026-03-10 09:15:00',2,'99.00','198.00'),(9,3,3,'2026-03-10 09:15:00',1,'79.00','79.00'),(10,3,10,'2026-03-10 09:15:00',1,'62.00','62.00'),(11,4,6,'2026-04-05 16:40:00',2,'65.00','130.00'),(12,4,11,'2026-04-05 16:40:00',1,'75.00','75.00'),(13,5,7,'2026-01-25 11:00:00',1,'88.00','88.00'),(14,5,8,'2026-01-25 11:00:00',1,'86.00','86.00'),(15,5,12,'2026-01-25 11:00:00',1,'120.00','120.00'),(16,6,2,'2026-05-12 13:30:00',1,'89.00','89.00'),(17,6,4,'2026-05-12 13:30:00',1,'68.00','68.00'),(18,7,3,'2026-02-14 08:50:00',2,'79.00','158.00'),(20,7,13,'2026-02-14 08:50:00',1,'110.00','110.00'),(21,8,5,'2026-06-01 10:00:00',1,'72.00','72.00'),(22,8,6,'2026-06-01 10:00:00',1,'65.00','65.00'),(23,8,14,'2026-06-01 10:00:00',1,'95.00','95.00'),(27,10,2,'2026-04-18 09:30:00',1,'89.00','89.00'),(28,10,7,'2026-04-18 09:30:00',1,'88.00','88.00'),(29,10,10,'2026-04-18 09:30:00',1,'62.00','62.00'),(34,12,12,'2026-06-10 11:20:00',1,'120.00','120.00'),(35,12,13,'2026-06-10 11:20:00',1,'110.00','110.00'),(36,13,1,'2026-06-24 11:12:39',1,'99.00','99.00'),(37,13,2,'2026-06-24 11:12:39',1,'89.00','89.00'),(38,14,1,'2026-06-24 12:51:18',1,'99.00','99.00'),(39,14,3,'2026-06-24 12:51:18',1,'79.00','79.00'),(40,15,1,'2026-06-24 14:42:28',1,'99.00','99.00'),(41,15,12,'2026-06-24 14:42:28',1,'120.00','120.00'),(42,15,13,'2026-06-24 14:42:28',1,'110.00','110.00');
/*!40000 ALTER TABLE `items` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping data for table `orders`
--

LOCK TABLES `orders` WRITE;
/*!40000 ALTER TABLE `orders` DISABLE KEYS */;
INSERT INTO `orders` VALUES (13,'admin'),(15,'admin'),(3,'lisi'),(4,'lisi'),(14,'qqq'),(5,'wangwu'),(6,'wangwu'),(1,'zhangsan'),(2,'zhangsan'),(7,'zhaoliu'),(8,'zhaoliu'),(12,'zhengshi'),(10,'zhouba');
/*!40000 ALTER TABLE `orders` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping data for table `permissions`
--

LOCK TABLES `permissions` WRITE;
/*!40000 ALTER TABLE `permissions` DISABLE KEYS */;
INSERT INTO `permissions` VALUES (1,'user:view','查看用户列表','用户管理'),(2,'user:add','添加用户','用户管理'),(3,'user:edit','编辑用户','用户管理'),(4,'user:delete','删除用户','用户管理'),(5,'book:view','查看图书','图书管理'),(6,'book:add','添加图书','图书管理'),(7,'book:edit','编辑图书','图书管理'),(8,'book:delete','删除图书','图书管理'),(9,'order:view','查看订单','订单管理'),(10,'order:edit','修改订单状态','订单管理'),(11,'order:delete','删除订单','订单管理'),(12,'cart:add','加入购物车','购物车'),(13,'cart:edit','修改购物车','购物车'),(14,'cart:delete','删除购物车项','购物车'),(15,'cart:view','查看购物车','购物车');
/*!40000 ALTER TABLE `permissions` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping data for table `role_perms`
--

LOCK TABLES `role_perms` WRITE;
/*!40000 ALTER TABLE `role_perms` DISABLE KEYS */;
INSERT INTO `role_perms` VALUES (15,1,1),(12,1,2),(14,1,3),(13,1,4),(4,1,5),(1,1,6),(3,1,7),(2,1,8),(11,1,9),(10,1,10),(9,1,11),(5,1,12),(7,1,13),(6,1,14),(8,1,15),(16,2,5),(17,2,9),(18,2,12),(19,2,13),(20,2,14),(21,2,15);
/*!40000 ALTER TABLE `role_perms` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping data for table `roles`
--

LOCK TABLES `roles` WRITE;
/*!40000 ALTER TABLE `roles` DISABLE KEYS */;
INSERT INTO `roles` VALUES (1,'admin','系统管理员，拥有所有权限'),(2,'user','普通用户，仅拥有基础浏览和下单权限');
/*!40000 ALTER TABLE `roles` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping data for table `user_roles`
--

LOCK TABLES `user_roles` WRITE;
/*!40000 ALTER TABLE `user_roles` DISABLE KEYS */;
INSERT INTO `user_roles` VALUES (1,'admin',1),(3,'lisi',2),(10,'qqq',2),(4,'wangwu',2),(2,'zhangsan',2),(5,'zhaoliu',2),(9,'zhengshi',2),(7,'zhouba',2);
/*!40000 ALTER TABLE `user_roles` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping data for table `userinfo`
--

LOCK TABLES `userinfo` WRITE;
/*!40000 ALTER TABLE `userinfo` DISABLE KEYS */;
INSERT INTO `userinfo` VALUES ('admin','$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi','admin@ebook.com'),('lisi','$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi','lisi@163.com'),('qqq','$2a$10$02Fp9z5nCVjnqTFU483iMeDfG3Pa9y/7cwflmGxu8f5QdWiOIphXa','qqq@qq.com'),('wangwu','$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi','wangwu@163.com'),('zhangsan','$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi','zhangsan@163.com'),('zhaoliu','$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi','zhaoliu@163.com'),('zhengshi','$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi','zhengshi@163.com'),('zhouba','$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi','zhouba@163.com');
/*!40000 ALTER TABLE `userinfo` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-06-24 15:03:54
