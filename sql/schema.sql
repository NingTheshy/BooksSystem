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
-- Table structure for table `books`
--

DROP TABLE IF EXISTS `books`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `books` (
  `BID` int NOT NULL AUTO_INCREMENT COMMENT '图书编号（主键）',
  `BOOKNAME` varchar(50) NOT NULL COMMENT '图书名称',
  `B_PRICE` varchar(10) NOT NULL COMMENT '价格',
  `IMAGE` varchar(100) DEFAULT NULL COMMENT '图书图片存放路径',
  `STOCK` int NOT NULL COMMENT '库存数',
  PRIMARY KEY (`BID`)
) ENGINE=InnoDB AUTO_INCREMENT=16 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='图书信息表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `items`
--

DROP TABLE IF EXISTS `items`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `items` (
  `IID` int NOT NULL AUTO_INCREMENT COMMENT '明细编号（主键）',
  `OID` int NOT NULL COMMENT '订单编号（外键）',
  `BID` int NOT NULL COMMENT '图书编号（外键）',
  `CREATEDATE` varchar(50) NOT NULL COMMENT '下单时间',
  `COUNT` int NOT NULL COMMENT '购买数量',
  `PRICE` varchar(50) NOT NULL COMMENT '单价',
  `TOTAL_PRICE` varchar(50) NOT NULL COMMENT '总价',
  PRIMARY KEY (`IID`),
  KEY `OID` (`OID`),
  KEY `BID` (`BID`),
  CONSTRAINT `items_ibfk_1` FOREIGN KEY (`OID`) REFERENCES `orders` (`OID`) ON DELETE CASCADE,
  CONSTRAINT `items_ibfk_2` FOREIGN KEY (`BID`) REFERENCES `books` (`BID`) ON DELETE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=43 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='订单明细表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `orders`
--

DROP TABLE IF EXISTS `orders`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `orders` (
  `OID` int NOT NULL AUTO_INCREMENT COMMENT '订单编号（主键）',
  `USERNAME` varchar(50) NOT NULL COMMENT '用户名（外键）',
  PRIMARY KEY (`OID`),
  KEY `USERNAME` (`USERNAME`),
  CONSTRAINT `orders_ibfk_1` FOREIGN KEY (`USERNAME`) REFERENCES `userinfo` (`USERNAME`) ON DELETE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=16 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='订单表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `permissions`
--

DROP TABLE IF EXISTS `permissions`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `permissions` (
  `PERM_ID` int NOT NULL AUTO_INCREMENT COMMENT '权限ID（主键）',
  `PERM_CODE` varchar(50) NOT NULL COMMENT '权限编码（如 user:add）',
  `PERM_NAME` varchar(50) NOT NULL COMMENT '权限名称（如 添加用户）',
  `MODULE` varchar(30) DEFAULT NULL COMMENT '所属模块（如 用户管理）',
  PRIMARY KEY (`PERM_ID`),
  UNIQUE KEY `uk_perm_code` (`PERM_CODE`)
) ENGINE=InnoDB AUTO_INCREMENT=16 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='权限表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `role_perms`
--

DROP TABLE IF EXISTS `role_perms`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `role_perms` (
  `ID` int NOT NULL AUTO_INCREMENT COMMENT '主键',
  `ROLE_ID` int NOT NULL COMMENT '角色ID（外键）',
  `PERM_ID` int NOT NULL COMMENT '权限ID（外键）',
  PRIMARY KEY (`ID`),
  UNIQUE KEY `uk_role_perm` (`ROLE_ID`,`PERM_ID`),
  KEY `PERM_ID` (`PERM_ID`),
  CONSTRAINT `role_perms_ibfk_1` FOREIGN KEY (`ROLE_ID`) REFERENCES `roles` (`ROLE_ID`) ON DELETE CASCADE,
  CONSTRAINT `role_perms_ibfk_2` FOREIGN KEY (`PERM_ID`) REFERENCES `permissions` (`PERM_ID`) ON DELETE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=22 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='角色权限关联表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `roles`
--

DROP TABLE IF EXISTS `roles`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `roles` (
  `ROLE_ID` int NOT NULL AUTO_INCREMENT COMMENT '角色ID（主键）',
  `ROLE_NAME` varchar(30) NOT NULL COMMENT '角色名称',
  `ROLE_DESC` varchar(100) DEFAULT NULL COMMENT '角色描述',
  PRIMARY KEY (`ROLE_ID`),
  UNIQUE KEY `uk_role_name` (`ROLE_NAME`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='角色表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `user_roles`
--

DROP TABLE IF EXISTS `user_roles`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `user_roles` (
  `ID` int NOT NULL AUTO_INCREMENT COMMENT '主键',
  `USERNAME` varchar(50) NOT NULL COMMENT '用户名（外键）',
  `ROLE_ID` int NOT NULL COMMENT '角色ID（外键）',
  PRIMARY KEY (`ID`),
  UNIQUE KEY `uk_user_role` (`USERNAME`,`ROLE_ID`),
  KEY `ROLE_ID` (`ROLE_ID`),
  CONSTRAINT `user_roles_ibfk_1` FOREIGN KEY (`USERNAME`) REFERENCES `userinfo` (`USERNAME`) ON DELETE CASCADE,
  CONSTRAINT `user_roles_ibfk_2` FOREIGN KEY (`ROLE_ID`) REFERENCES `roles` (`ROLE_ID`) ON DELETE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='用户角色关联表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `userinfo`
--

DROP TABLE IF EXISTS `userinfo`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `userinfo` (
  `USERNAME` varchar(50) NOT NULL COMMENT '用户名（主键）',
  `PASSWORD` varchar(80) NOT NULL COMMENT '密码',
  `EMAIL` varchar(50) NOT NULL COMMENT '邮箱地址',
  PRIMARY KEY (`USERNAME`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='用户信息表';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-06-24 15:03:11
