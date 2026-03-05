-- MySQL dump 10.13  Distrib 5.7.31, for Linux (x86_64)
--
-- Host: localhost    Database: yx6xt44u26
-- ------------------------------------------------------
-- Server version	5.7.31

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Current Database: `yx6xt44u26`
--

/*!40000 DROP DATABASE IF EXISTS `yx6xt44u26`*/;

CREATE DATABASE /*!32312 IF NOT EXISTS*/ `yx6xt44u26` /*!40100 DEFAULT CHARACTER SET utf8mb4 */;

USE `yx6xt44u26`;

--
-- Table structure for table `baomingxinxi`
--

DROP TABLE IF EXISTS `baomingxinxi`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `baomingxinxi` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `saishimingcheng` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '赛事名称',
  `saishineirong` longtext COLLATE utf8mb4_unicode_ci COMMENT '赛事内容',
  `bisaididian` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '比赛地点',
  `bisaishijian` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '比赛时间',
  `saishitupian` longtext COLLATE utf8mb4_unicode_ci COMMENT '赛事图片',
  `baomingshijian` datetime DEFAULT NULL COMMENT '报名时间',
  `zhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '账号',
  `xingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '姓名',
  `crossuserid` bigint(20) DEFAULT NULL COMMENT '跨表用户id',
  `crossrefid` bigint(20) DEFAULT NULL COMMENT '跨表主键id',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '审核回复',
  PRIMARY KEY (`id`),
  KEY `zhanghao` (`zhanghao`,`xingming`),
  CONSTRAINT `baomingxinxi_ibfk_1` FOREIGN KEY (`zhanghao`, `xingming`) REFERENCES `yonghu` (`zhanghao`, `xingming`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='报名信息';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `baomingxinxi`
--

LOCK TABLES `baomingxinxi` WRITE;
/*!40000 ALTER TABLE `baomingxinxi` DISABLE KEYS */;
INSERT INTO `baomingxinxi` VALUES (1,'2025-12-24 09:08:45','像素冒险王','以“关卡闯关+道具收集”为核心，面向手机端青少年用户，采用“免费内购”模式。短期：迭代v260版本，新增10个主题关卡（森林、洞穴、太空）与5类特色道具（加速、护盾、双倍收集）；中期：优化像素画风细节，加入角色皮肤解锁系统；长期：搭建关卡排行榜与好友挑战机制，内购道具聚焦“关卡助力+外观装饰”，通过限时活动（如像素嘉年华）提升青少年用户活跃度与付费意愿。','比赛地点1','比赛时间1','upload/baomingxinxi_像素冒险王1.jpg,upload/baomingxinxi_像素冒险王2.jpg,upload/baomingxinxi_像素冒险王3.jpg','2025-12-24 17:08:45','006','赵静',1,1,'是',''),(2,'2025-12-24 09:08:45','烹饪大师','：以“菜谱解锁+餐厅经营”为核心，面向手机端女性玩家，采用“免费广告”盈利模式。短期：更新v360版本菜谱品类（中餐、西餐、甜品），优化餐厅装修与运营系统；中期：加入社交互动（好友餐厅互访、美食分享）；长期：接入美食、厨具类广告投放，推出“广告解锁高级菜谱、餐厅装饰”功能，打造女性向美食经营社群，提升用户留存与广告变现效率。','比赛地点2','比赛时间2','upload/baomingxinxi_烹饪大师1.jpg,upload/baomingxinxi_烹饪大师2.jpg,upload/baomingxinxi_烹饪大师3.jpg','2025-12-24 17:08:45','012','胡燕',2,2,'是',''),(3,'2025-12-24 09:08:45','恐怖医院','核心玩法“密室逃脱+剧情推理”，覆盖PC+主机端，面向成年玩家，采用“付费下载”模式。上线后优化：更新v150版本剧情分支（多结局设定），强化恐怖氛围营造（音效、光影、场景互动）；长期：推出DLC新密室（如医院地下室、废弃病房），搭建玩家剧情讨论社群，通过付费下载+剧情扩展包实现盈利，聚焦“沉浸式解谜”核心体验。','比赛地点3','比赛时间3','upload/baomingxinxi_恐怖医院1.jpg,upload/baomingxinxi_恐怖医院2.jpg,upload/baomingxinxi_恐怖医院3.jpg','2025-12-24 17:08:45','014','高婷',3,3,'是',''),(4,'2025-12-24 09:08:45','足球经理2024','核心玩法“球队管理+比赛模拟”，覆盖PC+主机端，面向体育爱好者，采用“买断制”预售模式。预售阶段：公布核心球队授权（五大联赛、国家队），开放预购专属福利（自定义球队徽章、初始资金加成）；上线阶段：优化v570版本AI战术逻辑与球员成长系统，支持全球多语言；长期：推出赛季更新DLC（球员转会数据、新赛事模式），强化体育爱好者社群运营（战队排名、战术分享）。','比赛地点4','比赛时间4','upload/baomingxinxi_足球经理20241.jpg,upload/baomingxinxi_足球经理20242.jpg,upload/baomingxinxi_足球经理20243.jpg','2025-12-24 17:08:45','004','王丽',4,4,'是',''),(5,'2025-12-24 09:08:45','城市建造大师','核心玩法“城市建设+政策制定”，覆盖PC+主机端，面向全年龄段用户，采用“买断制”收费。测试阶段：收集城市建设操作便捷性、政策影响反馈，优化经济系统平衡；预上线阶段：更新v450版本建筑品类（住宅、商业、工业、景观），完善政策体系（税收、环保、交通）；上线阶段：推出“城市排行榜、好友城市互访”玩法，通过买断制+付费DLC（特色建筑、主题城市）实现盈利，打造全年龄段喜爱的模拟建造产品。','比赛地点5','比赛时间5','upload/baomingxinxi_城市建造大师1.jpg,upload/baomingxinxi_城市建造大师2.jpg,upload/baomingxinxi_城市建造大师3.jpg','2025-12-24 17:08:45','003','张伟',5,5,'是',''),(6,'2025-12-24 09:08:45','农场大作战','核心玩法“实时对战+资源抢夺”，面向手机端全年龄段用户，采用“免费内购”模式。短期：更新v310版本对战地图（农场、牧场、果园），优化资源产出与抢夺平衡；中期：加入战队系统与赛季排位赛，提升竞技性；长期：内购聚焦“对战道具、战队徽章、外观装饰”，通过每日任务、周末赛事拉动付费，维持实时对战的用户热度，打造全年龄段喜爱的多人竞技产品。','比赛地点6','比赛时间6','upload/baomingxinxi_农场大作战1.jpg,upload/baomingxinxi_农场大作战2.jpg,upload/baomingxinxi_农场大作战3.jpg','2025-12-24 17:08:45','009','郑明',6,6,'是',''),(7,'2025-12-24 09:08:45','赛车极限挑战','聚焦“多人联机漂移竞技”核心，覆盖主机+手机双端，面向青少年用户，采用“买断制”收费。测试阶段：收集联机稳定性、漂移操作手感反馈，修复卡顿与BUG；预上线阶段：优化中英日韩多语言本地化，打造3类特色赛道（城市、山地、沙漠）与5款专属赛车；上线阶段：联合游戏主播开展漂移挑战赛，推出“买断制+DLC赛道包”组合，强化青少年用户社群运营（如排行榜、车队系统）','比赛地点7','比赛时间7','upload/baomingxinxi_赛车极限挑战1.jpg,upload/baomingxinxi_赛车极限挑战2.jpg,upload/baomingxinxi_赛车极限挑战3.jpg','2025-12-24 17:08:45','008','吴婷',7,7,'是',''),(8,'2025-12-24 09:08:45','星际战舰','核心玩法“舰队指挥+星际战争”，覆盖PC+主机端，面向硬核玩家，采用“付费下载”模式。上线后阶段一：更新v201版本舰队指挥系统（战术部署、船员管理），新增星际战场（星系、星云、黑洞）；阶段二：推出硬核PVP对战（舰队争霸赛）与高难度PVE副本（星际远征）；阶段三：通过付费DLC新增舰队蓝图、专属战术，强化“硬核策略”标签，吸引硬核玩家深度参与，实现付费下载后的持续盈利。','比赛地点8','比赛时间8','upload/baomingxinxi_星际战舰1.jpg,upload/baomingxinxi_星际战舰2.jpg,upload/baomingxinxi_星际战舰3.jpg','2025-12-24 17:08:45','013','林达',8,8,'是','');
/*!40000 ALTER TABLE `baomingxinxi` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `config`
--

DROP TABLE IF EXISTS `config`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `config` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` varchar(100) NOT NULL COMMENT '配置参数名称',
  `value` varchar(200) DEFAULT NULL COMMENT '配置参数值',
  `url` varchar(500) DEFAULT NULL COMMENT 'url',
  `type` int(11) DEFAULT NULL COMMENT '参数类型',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=29 DEFAULT CHARSET=utf8 COMMENT='配置文件';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `config`
--

LOCK TABLES `config` WRITE;
/*!40000 ALTER TABLE `config` DISABLE KEYS */;
INSERT INTO `config` VALUES (1,'picture1','upload/picture1.jpg',NULL,1),(2,'picture2','upload/picture2.jpg',NULL,1),(3,'picture3','upload/picture3.jpg',NULL,1),(11,'baidu','{\"appId\":\"49214550\",\"apiKey\":\"7Otjpv2kn0ljQk45qXOXh5MO\",\"secretKey\":\"BMfbXRbTIVaB4C3SbRTtGqDv1wHDvyXS\"}',NULL,2),(21,'bLoginBackgroundImg','',NULL,3),(22,'bRegisterBackgroundImg','',NULL,3),(23,'bIndexBackgroundImg','',NULL,3),(24,'bTopLogo','',NULL,3),(25,'bHomeLogo','',NULL,3),(26,'fLoginBackgroundImg','',NULL,3),(27,'fRegisterBackgroudImg','',NULL,3),(28,'fTopLogo','',NULL,3);
/*!40000 ALTER TABLE `config` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `discussremenyouxi`
--

DROP TABLE IF EXISTS `discussremenyouxi`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `discussremenyouxi` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `refid` bigint(20) NOT NULL COMMENT '关联表id',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `avatarurl` longtext COLLATE utf8mb4_unicode_ci COMMENT '头像',
  `nickname` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户名',
  `content` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '评论内容',
  `score` double DEFAULT NULL COMMENT '评分',
  `reply` longtext COLLATE utf8mb4_unicode_ci COMMENT '回复内容',
  `thumbsupnum` int(11) DEFAULT '0' COMMENT '赞',
  `crazilynum` int(11) DEFAULT '0' COMMENT '踩',
  `istop` int(11) DEFAULT '0' COMMENT '置顶(1:置顶,0:非置顶)',
  `tuserids` longtext COLLATE utf8mb4_unicode_ci COMMENT '赞用户ids',
  `cuserids` longtext COLLATE utf8mb4_unicode_ci COMMENT '踩用户ids',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='热门游戏评论';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `discussremenyouxi`
--

LOCK TABLES `discussremenyouxi` WRITE;
/*!40000 ALTER TABLE `discussremenyouxi` DISABLE KEYS */;
/*!40000 ALTER TABLE `discussremenyouxi` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `discussyouxigonglve`
--

DROP TABLE IF EXISTS `discussyouxigonglve`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `discussyouxigonglve` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `refid` bigint(20) NOT NULL COMMENT '关联表id',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `avatarurl` longtext COLLATE utf8mb4_unicode_ci COMMENT '头像',
  `nickname` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户名',
  `content` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '评论内容',
  `reply` longtext COLLATE utf8mb4_unicode_ci COMMENT '回复内容',
  `thumbsupnum` int(11) DEFAULT '0' COMMENT '赞',
  `crazilynum` int(11) DEFAULT '0' COMMENT '踩',
  `istop` int(11) DEFAULT '0' COMMENT '置顶(1:置顶,0:非置顶)',
  `tuserids` longtext COLLATE utf8mb4_unicode_ci COMMENT '赞用户ids',
  `cuserids` longtext COLLATE utf8mb4_unicode_ci COMMENT '踩用户ids',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='游戏攻略评论';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `discussyouxigonglve`
--

LOCK TABLES `discussyouxigonglve` WRITE;
/*!40000 ALTER TABLE `discussyouxigonglve` DISABLE KEYS */;
/*!40000 ALTER TABLE `discussyouxigonglve` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `discussyouxisaishi`
--

DROP TABLE IF EXISTS `discussyouxisaishi`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `discussyouxisaishi` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `refid` bigint(20) NOT NULL COMMENT '关联表id',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `avatarurl` longtext COLLATE utf8mb4_unicode_ci COMMENT '头像',
  `nickname` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户名',
  `content` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '评论内容',
  `reply` longtext COLLATE utf8mb4_unicode_ci COMMENT '回复内容',
  `thumbsupnum` int(11) DEFAULT '0' COMMENT '赞',
  `crazilynum` int(11) DEFAULT '0' COMMENT '踩',
  `istop` int(11) DEFAULT '0' COMMENT '置顶(1:置顶,0:非置顶)',
  `tuserids` longtext COLLATE utf8mb4_unicode_ci COMMENT '赞用户ids',
  `cuserids` longtext COLLATE utf8mb4_unicode_ci COMMENT '踩用户ids',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='游戏赛事评论';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `discussyouxisaishi`
--

LOCK TABLES `discussyouxisaishi` WRITE;
/*!40000 ALTER TABLE `discussyouxisaishi` DISABLE KEYS */;
/*!40000 ALTER TABLE `discussyouxisaishi` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `discussyouxishipin`
--

DROP TABLE IF EXISTS `discussyouxishipin`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `discussyouxishipin` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `refid` bigint(20) NOT NULL COMMENT '关联表id',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `avatarurl` longtext COLLATE utf8mb4_unicode_ci COMMENT '头像',
  `nickname` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户名',
  `content` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '评论内容',
  `reply` longtext COLLATE utf8mb4_unicode_ci COMMENT '回复内容',
  `thumbsupnum` int(11) DEFAULT '0' COMMENT '赞',
  `crazilynum` int(11) DEFAULT '0' COMMENT '踩',
  `istop` int(11) DEFAULT '0' COMMENT '置顶(1:置顶,0:非置顶)',
  `tuserids` longtext COLLATE utf8mb4_unicode_ci COMMENT '赞用户ids',
  `cuserids` longtext COLLATE utf8mb4_unicode_ci COMMENT '踩用户ids',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='游戏视频评论';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `discussyouxishipin`
--

LOCK TABLES `discussyouxishipin` WRITE;
/*!40000 ALTER TABLE `discussyouxishipin` DISABLE KEYS */;
/*!40000 ALTER TABLE `discussyouxishipin` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `forum`
--

DROP TABLE IF EXISTS `forum`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `forum` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `title` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '帖子标题',
  `content` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '帖子内容',
  `parentid` bigint(20) DEFAULT NULL COMMENT '父节点id',
  `username` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户名',
  `avatarurl` longtext COLLATE utf8mb4_unicode_ci COMMENT '头像',
  `isdone` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '状态',
  `istop` int(11) DEFAULT '0' COMMENT '是否置顶',
  `toptime` datetime DEFAULT NULL COMMENT '置顶时间',
  `cover` longtext COLLATE utf8mb4_unicode_ci COMMENT '封面',
  `isanon` int(11) DEFAULT '0' COMMENT '是否匿名(1:是,0:否)',
  `delflag` int(11) DEFAULT '0' COMMENT '是否删除(1:是,0:否)',
  `typename` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '分类名称',
  `userid` bigint(20) DEFAULT NULL COMMENT '用户id',
  PRIMARY KEY (`id`),
  KEY `typename` (`typename`),
  CONSTRAINT `forum_ibfk_1` FOREIGN KEY (`typename`) REFERENCES `forumtype` (`typename`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='游戏论坛';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `forum`
--

LOCK TABLES `forum` WRITE;
/*!40000 ALTER TABLE `forum` DISABLE KEYS */;
INSERT INTO `forum` VALUES (1,'2025-12-24 09:08:45','像素冒险王','以“关卡闯关+道具收集”为核心，面向手机端青少年用户，采用“免费内购”模式。短期：迭代v260版本，新增10个主题关卡（森林、洞穴、太空）与5类特色道具（加速、护盾、双倍收集）；中期：优化像素画风细节，加入角色皮肤解锁系统；长期：搭建关卡排行榜与好友挑战机制，内购道具聚焦“关卡助力+外观装饰”，通过限时活动（如像素嘉年华）提升青少年用户活跃度与付费意愿。',0,'用户名1','upload/forum_avatarurl1.jpg,upload/forum_avatarurl2.jpg,upload/forum_avatarurl3.jpg','开放',0,'2025-12-24 17:08:45','upload/forum_cover1.jpg,upload/forum_cover2.jpg,upload/forum_cover3.jpg',1,0,'休闲',1),(2,'2025-12-24 09:08:45','烹饪大师','：以“菜谱解锁+餐厅经营”为核心，面向手机端女性玩家，采用“免费广告”盈利模式。短期：更新v360版本菜谱品类（中餐、西餐、甜品），优化餐厅装修与运营系统；中期：加入社交互动（好友餐厅互访、美食分享）；长期：接入美食、厨具类广告投放，推出“广告解锁高级菜谱、餐厅装饰”功能，打造女性向美食经营社群，提升用户留存与广告变现效率。',0,'用户名2','upload/forum_avatarurl2.jpg,upload/forum_avatarurl3.jpg,upload/forum_avatarurl4.jpg','开放',0,'2025-12-24 17:08:45','upload/forum_cover2.jpg,upload/forum_cover3.jpg,upload/forum_cover4.jpg',2,0,'模拟',2),(3,'2025-12-24 09:08:45','恐怖医院','核心玩法“密室逃脱+剧情推理”，覆盖PC+主机端，面向成年玩家，采用“付费下载”模式。上线后优化：更新v150版本剧情分支（多结局设定），强化恐怖氛围营造（音效、光影、场景互动）；长期：推出DLC新密室（如医院地下室、废弃病房），搭建玩家剧情讨论社群，通过付费下载+剧情扩展包实现盈利，聚焦“沉浸式解谜”核心体验。',0,'用户名3','upload/forum_avatarurl3.jpg,upload/forum_avatarurl4.jpg,upload/forum_avatarurl5.jpg','开放',0,'2025-12-24 17:08:45','upload/forum_cover3.jpg,upload/forum_cover4.jpg,upload/forum_cover5.jpg',3,0,'解谜',3),(4,'2025-12-24 09:08:45','足球经理2024','核心玩法“球队管理+比赛模拟”，覆盖PC+主机端，面向体育爱好者，采用“买断制”预售模式。预售阶段：公布核心球队授权（五大联赛、国家队），开放预购专属福利（自定义球队徽章、初始资金加成）；上线阶段：优化v570版本AI战术逻辑与球员成长系统，支持全球多语言；长期：推出赛季更新DLC（球员转会数据、新赛事模式），强化体育爱好者社群运营（战队排名、战术分享）。',0,'用户名4','upload/forum_avatarurl4.jpg,upload/forum_avatarurl5.jpg,upload/forum_avatarurl6.jpg','开放',0,'2025-12-24 17:08:45','upload/forum_cover4.jpg,upload/forum_cover5.jpg,upload/forum_cover6.jpg',4,0,'体育',4),(5,'2025-12-24 09:08:45','城市建造大师','核心玩法“城市建设+政策制定”，覆盖PC+主机端，面向全年龄段用户，采用“买断制”收费。测试阶段：收集城市建设操作便捷性、政策影响反馈，优化经济系统平衡；预上线阶段：更新v450版本建筑品类（住宅、商业、工业、景观），完善政策体系（税收、环保、交通）；上线阶段：推出“城市排行榜、好友城市互访”玩法，通过买断制+付费DLC（特色建筑、主题城市）实现盈利，打造全年龄段喜爱的模拟建造产品。',0,'用户名5','upload/forum_avatarurl5.jpg,upload/forum_avatarurl6.jpg,upload/forum_avatarurl7.jpg','开放',0,'2025-12-24 17:08:45','upload/forum_cover5.jpg,upload/forum_cover6.jpg,upload/forum_cover7.jpg',5,0,'模拟',5),(6,'2025-12-24 09:08:45','农场大作战','核心玩法“实时对战+资源抢夺”，面向手机端全年龄段用户，采用“免费内购”模式。短期：更新v310版本对战地图（农场、牧场、果园），优化资源产出与抢夺平衡；中期：加入战队系统与赛季排位赛，提升竞技性；长期：内购聚焦“对战道具、战队徽章、外观装饰”，通过每日任务、周末赛事拉动付费，维持实时对战的用户热度，打造全年龄段喜爱的多人竞技产品。',0,'用户名6','upload/forum_avatarurl6.jpg,upload/forum_avatarurl7.jpg,upload/forum_avatarurl8.jpg','开放',0,'2025-12-24 17:08:45','upload/forum_cover6.jpg,upload/forum_cover7.jpg,upload/forum_cover8.jpg',6,0,'多人竞技',6),(7,'2025-12-24 09:08:45','赛车极限挑战','聚焦“多人联机漂移竞技”核心，覆盖主机+手机双端，面向青少年用户，采用“买断制”收费。测试阶段：收集联机稳定性、漂移操作手感反馈，修复卡顿与BUG；预上线阶段：优化中英日韩多语言本地化，打造3类特色赛道（城市、山地、沙漠）与5款专属赛车；上线阶段：联合游戏主播开展漂移挑战赛，推出“买断制+DLC赛道包”组合，强化青少年用户社群运营（如排行榜、车队系统）',0,'用户名7','upload/forum_avatarurl7.jpg,upload/forum_avatarurl8.jpg,upload/forum_avatarurl1.jpg','开放',0,'2025-12-24 17:08:45','upload/forum_cover7.jpg,upload/forum_cover8.jpg,upload/forum_cover1.jpg',7,0,'竞速',7),(8,'2025-12-24 09:08:45','星际战舰','核心玩法“舰队指挥+星际战争”，覆盖PC+主机端，面向硬核玩家，采用“付费下载”模式。上线后阶段一：更新v201版本舰队指挥系统（战术部署、船员管理），新增星际战场（星系、星云、黑洞）；阶段二：推出硬核PVP对战（舰队争霸赛）与高难度PVE副本（星际远征）；阶段三：通过付费DLC新增舰队蓝图、专属战术，强化“硬核策略”标签，吸引硬核玩家深度参与，实现付费下载后的持续盈利。',0,'用户名8','upload/forum_avatarurl8.jpg,upload/forum_avatarurl1.jpg,upload/forum_avatarurl2.jpg','开放',0,'2025-12-24 17:08:45','upload/forum_cover8.jpg,upload/forum_cover1.jpg,upload/forum_cover2.jpg',8,0,'策略',8);
/*!40000 ALTER TABLE `forum` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `forumtype`
--

DROP TABLE IF EXISTS `forumtype`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `forumtype` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `typename` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '分类名称',
  PRIMARY KEY (`id`),
  KEY `forumtype_8m50` (`typename`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='论坛类型';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `forumtype`
--

LOCK TABLES `forumtype` WRITE;
/*!40000 ALTER TABLE `forumtype` DISABLE KEYS */;
INSERT INTO `forumtype` VALUES (1,'2025-12-24 09:08:45','休闲'),(2,'2025-12-24 09:08:45','模拟'),(3,'2025-12-24 09:08:45','解谜'),(4,'2025-12-24 09:08:45','体育'),(5,'2025-12-24 09:08:45','模拟'),(6,'2025-12-24 09:08:45','多人竞技'),(7,'2025-12-24 09:08:45','竞速'),(8,'2025-12-24 09:08:45','策略');
/*!40000 ALTER TABLE `forumtype` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `news`
--

DROP TABLE IF EXISTS `news`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `news` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `title` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '标题',
  `introduction` longtext COLLATE utf8mb4_unicode_ci COMMENT '简介',
  `picture` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '图片',
  `content` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '内容',
  `name` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '发布人',
  `headportrait` longtext COLLATE utf8mb4_unicode_ci COMMENT '头像',
  `typename` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '分类名称',
  PRIMARY KEY (`id`),
  KEY `typename` (`typename`),
  CONSTRAINT `news_ibfk_1` FOREIGN KEY (`typename`) REFERENCES `newstype` (`typename`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='游戏资讯';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `news`
--

LOCK TABLES `news` WRITE;
/*!40000 ALTER TABLE `news` DISABLE KEYS */;
INSERT INTO `news` VALUES (1,'2025-12-24 09:08:45','像素冒险王','休闲','upload/news_picture1.jpg','关卡闯关道具收集','发布人1','upload/news_headportrait1.jpg','分类名称1'),(2,'2025-12-24 09:08:45','烹饪大师','模拟','upload/news_picture2.jpg','菜谱解锁餐厅经营','发布人2','upload/news_headportrait2.jpg','分类名称2'),(3,'2025-12-24 09:08:45','恐怖医院','解谜','upload/news_picture3.jpg','密室逃脱剧情推理','发布人3','upload/news_headportrait3.jpg','分类名称3'),(4,'2025-12-24 09:08:45','足球经理2024','体育','upload/news_picture4.jpg','球队管理比赛模拟','发布人4','upload/news_headportrait4.jpg','分类名称4'),(5,'2025-12-24 09:08:45','城市建造大师','模拟','upload/news_picture5.jpg','城市建设政策制定','发布人5','upload/news_headportrait5.jpg','分类名称5'),(6,'2025-12-24 09:08:45','农场大作战','多人竞技','upload/news_picture6.jpg','实时对战资源抢夺','发布人6','upload/news_headportrait6.jpg','分类名称6'),(7,'2025-12-24 09:08:45','赛车极限挑战','竞速','upload/news_picture7.jpg','多人联机漂移竞技','发布人7','upload/news_headportrait7.jpg','分类名称7'),(8,'2025-12-24 09:08:45','星际战舰','策略','upload/news_picture8.jpg','舰队指挥星际战争','发布人8','upload/news_headportrait8.jpg','分类名称8');
/*!40000 ALTER TABLE `news` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `newstype`
--

DROP TABLE IF EXISTS `newstype`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `newstype` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `typename` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '分类名称',
  PRIMARY KEY (`id`),
  KEY `newstype_2m26` (`typename`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='资讯分类';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `newstype`
--

LOCK TABLES `newstype` WRITE;
/*!40000 ALTER TABLE `newstype` DISABLE KEYS */;
INSERT INTO `newstype` VALUES (1,'2025-12-24 09:08:45','分类名称1'),(2,'2025-12-24 09:08:45','分类名称2'),(3,'2025-12-24 09:08:45','分类名称3'),(4,'2025-12-24 09:08:45','分类名称4'),(5,'2025-12-24 09:08:45','分类名称5'),(6,'2025-12-24 09:08:45','分类名称6'),(7,'2025-12-24 09:08:45','分类名称7'),(8,'2025-12-24 09:08:45','分类名称8');
/*!40000 ALTER TABLE `newstype` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `remenyouxi`
--

DROP TABLE IF EXISTS `remenyouxi`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `remenyouxi` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `youximingcheng` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '游戏名称',
  `youxileixing` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '游戏类型',
  `youxibanben` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '游戏版本',
  `kaifashang` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '开发商',
  `shoufeimoshi` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '收费模式',
  `yunxingshebei` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '运行设备',
  `youxiwanfa` longtext COLLATE utf8mb4_unicode_ci COMMENT '游戏玩法',
  `youxitupian` longtext COLLATE utf8mb4_unicode_ci COMMENT '游戏图片',
  `youxishipin` longtext COLLATE utf8mb4_unicode_ci COMMENT '游戏视频',
  `faburiqi` date DEFAULT NULL COMMENT '发布日期',
  `thumbsupnum` int(11) DEFAULT '0' COMMENT '赞',
  `crazilynum` int(11) DEFAULT '0' COMMENT '踩',
  `clicktime` datetime DEFAULT NULL COMMENT '最近点击时间',
  `clicknum` int(11) DEFAULT '0' COMMENT '点击次数',
  `discussnum` int(11) DEFAULT '0' COMMENT '评论数',
  `totalscore` double DEFAULT '0' COMMENT '评分',
  `storeupnum` int(11) DEFAULT '0' COMMENT '收藏数',
  PRIMARY KEY (`id`),
  KEY `youxileixing` (`youxileixing`),
  CONSTRAINT `remenyouxi_ibfk_1` FOREIGN KEY (`youxileixing`) REFERENCES `youxileixing` (`youxileixing`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='热门游戏';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `remenyouxi`
--

LOCK TABLES `remenyouxi` WRITE;
/*!40000 ALTER TABLE `remenyouxi` DISABLE KEYS */;
INSERT INTO `remenyouxi` VALUES (1,'2025-12-24 09:08:45','像素冒险王','休闲','v260','像素工坊','免费内购','手机','关卡闯关道具收集','upload/remenyouxi_像素冒险王1.jpg,upload/remenyouxi_像素冒险王2.jpg,upload/remenyouxi_像素冒险王3.jpg','','2025-12-24',1,1,'2025-12-24 17:08:45',1,0,0,1),(2,'2025-12-24 09:08:45','烹饪大师','模拟','v360','美食工作','免费广告','手机','菜谱解锁餐厅经营','upload/remenyouxi_烹饪大师1.jpg,upload/remenyouxi_烹饪大师2.jpg,upload/remenyouxi_烹饪大师3.jpg','','2025-12-24',2,2,'2025-12-24 17:08:45',3,0,0,2),(3,'2025-12-24 09:08:45','恐怖医院','解谜','v150','惊悚游戏','付费下载','PC主机','密室逃脱剧情推理','upload/remenyouxi_恐怖医院1.jpg,upload/remenyouxi_恐怖医院2.jpg,upload/remenyouxi_恐怖医院3.jpg','','2025-12-24',3,3,'2025-12-24 17:08:45',3,0,0,3),(4,'2025-12-24 09:08:45','足球经理2024','体育','v570','体育模拟','买断制','PC主机','球队管理比赛模拟','upload/remenyouxi_足球经理20241.jpg,upload/remenyouxi_足球经理20242.jpg,upload/remenyouxi_足球经理20243.jpg','','2025-12-24',4,4,'2025-12-24 17:08:45',4,0,0,4),(5,'2025-12-24 09:08:45','城市建造大师','模拟','v450','城市规划','买断制','PC主机','城市建设政策制定','upload/remenyouxi_城市建造大师1.jpg,upload/remenyouxi_城市建造大师2.jpg,upload/remenyouxi_城市建造大师3.jpg','','2025-12-24',5,5,'2025-12-24 17:08:45',5,0,0,5),(6,'2025-12-24 09:08:45','农场大作战','多人竞技','v310','欢乐互动','免费内购','手机','实时对战资源抢夺','upload/remenyouxi_农场大作战1.jpg,upload/remenyouxi_农场大作战2.jpg,upload/remenyouxi_农场大作战3.jpg','','2025-12-24',6,6,'2025-12-24 17:08:45',6,0,0,6),(7,'2025-12-24 09:08:45','赛车极限挑战','竞速','v210','极速游戏','买断制','主机手机','多人联机漂移竞技','upload/remenyouxi_赛车极限挑战1.jpg,upload/remenyouxi_赛车极限挑战2.jpg,upload/remenyouxi_赛车极限挑战3.jpg','','2025-12-24',7,7,'2025-12-24 17:08:45',7,0,0,7),(8,'2025-12-24 09:08:45','星际战舰','策略','v201','银河游戏','付费下载','PC主机','舰队指挥星际战争','upload/remenyouxi_星际战舰1.jpg,upload/remenyouxi_星际战舰2.jpg,upload/remenyouxi_星际战舰3.jpg','','2025-12-24',8,8,'2025-12-24 17:08:45',8,0,0,8);
/*!40000 ALTER TABLE `remenyouxi` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `saishijieguo`
--

DROP TABLE IF EXISTS `saishijieguo`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `saishijieguo` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `saishimingcheng` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '赛事名称',
  `saishineirong` longtext COLLATE utf8mb4_unicode_ci COMMENT '赛事内容',
  `bisaididian` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '比赛地点',
  `bisaishijian` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '比赛时间',
  `saishitupian` longtext COLLATE utf8mb4_unicode_ci COMMENT '赛事图片',
  `bisaipaiming` int(11) DEFAULT NULL COMMENT '比赛排名',
  `bisaijiangpin` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '比赛奖品',
  `lurushijian` date DEFAULT NULL COMMENT '录入时间',
  `zhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '账号',
  `xingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '姓名',
  PRIMARY KEY (`id`),
  KEY `zhanghao` (`zhanghao`,`xingming`),
  CONSTRAINT `saishijieguo_ibfk_1` FOREIGN KEY (`zhanghao`, `xingming`) REFERENCES `yonghu` (`zhanghao`, `xingming`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='赛事结果';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `saishijieguo`
--

LOCK TABLES `saishijieguo` WRITE;
/*!40000 ALTER TABLE `saishijieguo` DISABLE KEYS */;
INSERT INTO `saishijieguo` VALUES (1,'2025-12-24 09:08:45','像素冒险王','以“关卡闯关+道具收集”为核心，面向手机端青少年用户，采用“免费内购”模式。短期：迭代v260版本，新增10个主题关卡（森林、洞穴、太空）与5类特色道具（加速、护盾、双倍收集）；中期：优化像素画风细节，加入角色皮肤解锁系统；长期：搭建关卡排行榜与好友挑战机制，内购道具聚焦“关卡助力+外观装饰”，通过限时活动（如像素嘉年华）提升青少年用户活跃度与付费意愿。','比赛地点1','比赛时间1','upload/saishijieguo_像素冒险王1.jpg,upload/saishijieguo_像素冒险王2.jpg,upload/saishijieguo_像素冒险王3.jpg',1,'比赛奖品1','2025-12-24','006','赵静'),(2,'2025-12-24 09:08:45','烹饪大师','：以“菜谱解锁+餐厅经营”为核心，面向手机端女性玩家，采用“免费广告”盈利模式。短期：更新v360版本菜谱品类（中餐、西餐、甜品），优化餐厅装修与运营系统；中期：加入社交互动（好友餐厅互访、美食分享）；长期：接入美食、厨具类广告投放，推出“广告解锁高级菜谱、餐厅装饰”功能，打造女性向美食经营社群，提升用户留存与广告变现效率。','比赛地点2','比赛时间2','upload/saishijieguo_烹饪大师1.jpg,upload/saishijieguo_烹饪大师2.jpg,upload/saishijieguo_烹饪大师3.jpg',2,'比赛奖品2','2025-12-24','012','胡燕'),(3,'2025-12-24 09:08:45','恐怖医院','核心玩法“密室逃脱+剧情推理”，覆盖PC+主机端，面向成年玩家，采用“付费下载”模式。上线后优化：更新v150版本剧情分支（多结局设定），强化恐怖氛围营造（音效、光影、场景互动）；长期：推出DLC新密室（如医院地下室、废弃病房），搭建玩家剧情讨论社群，通过付费下载+剧情扩展包实现盈利，聚焦“沉浸式解谜”核心体验。','比赛地点3','比赛时间3','upload/saishijieguo_恐怖医院1.jpg,upload/saishijieguo_恐怖医院2.jpg,upload/saishijieguo_恐怖医院3.jpg',3,'比赛奖品3','2025-12-24','014','高婷'),(4,'2025-12-24 09:08:45','足球经理2024','核心玩法“球队管理+比赛模拟”，覆盖PC+主机端，面向体育爱好者，采用“买断制”预售模式。预售阶段：公布核心球队授权（五大联赛、国家队），开放预购专属福利（自定义球队徽章、初始资金加成）；上线阶段：优化v570版本AI战术逻辑与球员成长系统，支持全球多语言；长期：推出赛季更新DLC（球员转会数据、新赛事模式），强化体育爱好者社群运营（战队排名、战术分享）。','比赛地点4','比赛时间4','upload/saishijieguo_足球经理20241.jpg,upload/saishijieguo_足球经理20242.jpg,upload/saishijieguo_足球经理20243.jpg',4,'比赛奖品4','2025-12-24','004','王丽'),(5,'2025-12-24 09:08:45','城市建造大师','核心玩法“城市建设+政策制定”，覆盖PC+主机端，面向全年龄段用户，采用“买断制”收费。测试阶段：收集城市建设操作便捷性、政策影响反馈，优化经济系统平衡；预上线阶段：更新v450版本建筑品类（住宅、商业、工业、景观），完善政策体系（税收、环保、交通）；上线阶段：推出“城市排行榜、好友城市互访”玩法，通过买断制+付费DLC（特色建筑、主题城市）实现盈利，打造全年龄段喜爱的模拟建造产品。','比赛地点5','比赛时间5','upload/saishijieguo_城市建造大师1.jpg,upload/saishijieguo_城市建造大师2.jpg,upload/saishijieguo_城市建造大师3.jpg',5,'比赛奖品5','2025-12-24','003','张伟'),(6,'2025-12-24 09:08:45','农场大作战','核心玩法“实时对战+资源抢夺”，面向手机端全年龄段用户，采用“免费内购”模式。短期：更新v310版本对战地图（农场、牧场、果园），优化资源产出与抢夺平衡；中期：加入战队系统与赛季排位赛，提升竞技性；长期：内购聚焦“对战道具、战队徽章、外观装饰”，通过每日任务、周末赛事拉动付费，维持实时对战的用户热度，打造全年龄段喜爱的多人竞技产品。','比赛地点6','比赛时间6','upload/saishijieguo_农场大作战1.jpg,upload/saishijieguo_农场大作战2.jpg,upload/saishijieguo_农场大作战3.jpg',6,'比赛奖品6','2025-12-24','009','郑明'),(7,'2025-12-24 09:08:45','赛车极限挑战','聚焦“多人联机漂移竞技”核心，覆盖主机+手机双端，面向青少年用户，采用“买断制”收费。测试阶段：收集联机稳定性、漂移操作手感反馈，修复卡顿与BUG；预上线阶段：优化中英日韩多语言本地化，打造3类特色赛道（城市、山地、沙漠）与5款专属赛车；上线阶段：联合游戏主播开展漂移挑战赛，推出“买断制+DLC赛道包”组合，强化青少年用户社群运营（如排行榜、车队系统）','比赛地点7','比赛时间7','upload/saishijieguo_赛车极限挑战1.jpg,upload/saishijieguo_赛车极限挑战2.jpg,upload/saishijieguo_赛车极限挑战3.jpg',7,'比赛奖品7','2025-12-24','008','吴婷'),(8,'2025-12-24 09:08:45','星际战舰','核心玩法“舰队指挥+星际战争”，覆盖PC+主机端，面向硬核玩家，采用“付费下载”模式。上线后阶段一：更新v201版本舰队指挥系统（战术部署、船员管理），新增星际战场（星系、星云、黑洞）；阶段二：推出硬核PVP对战（舰队争霸赛）与高难度PVE副本（星际远征）；阶段三：通过付费DLC新增舰队蓝图、专属战术，强化“硬核策略”标签，吸引硬核玩家深度参与，实现付费下载后的持续盈利。','比赛地点8','比赛时间8','upload/saishijieguo_星际战舰1.jpg,upload/saishijieguo_星际战舰2.jpg,upload/saishijieguo_星际战舰3.jpg',8,'比赛奖品8','2025-12-24','013','林达');
/*!40000 ALTER TABLE `saishijieguo` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `shipinleixing`
--

DROP TABLE IF EXISTS `shipinleixing`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `shipinleixing` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `shipinleixing` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '视频类型',
  PRIMARY KEY (`id`),
  UNIQUE KEY `shipinleixing` (`shipinleixing`),
  KEY `shipinleixing_1hge` (`shipinleixing`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='视频类型';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `shipinleixing`
--

LOCK TABLES `shipinleixing` WRITE;
/*!40000 ALTER TABLE `shipinleixing` DISABLE KEYS */;
INSERT INTO `shipinleixing` VALUES (1,'2025-12-24 09:08:45','休闲'),(2,'2025-12-24 09:08:45','模拟'),(3,'2025-12-24 09:08:45','解谜'),(4,'2025-12-24 09:08:45','体育'),(5,'2025-12-24 09:08:45','多人竞技'),(6,'2025-12-24 09:08:45','竞速'),(7,'2025-12-24 09:08:45','策略'),(8,'2025-12-24 09:08:45','视频类型8');
/*!40000 ALTER TABLE `shipinleixing` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `storeup`
--

DROP TABLE IF EXISTS `storeup`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `storeup` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `refid` bigint(20) DEFAULT NULL COMMENT '商品id',
  `tablename` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '表名',
  `name` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '名称',
  `picture` longtext COLLATE utf8mb4_unicode_ci COMMENT '图片',
  `type` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '1' COMMENT '类型',
  `inteltype` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '推荐类型',
  `remark` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='收藏表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `storeup`
--

LOCK TABLES `storeup` WRITE;
/*!40000 ALTER TABLE `storeup` DISABLE KEYS */;
/*!40000 ALTER TABLE `storeup` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `token`
--

DROP TABLE IF EXISTS `token`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `token` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `username` varchar(100) NOT NULL COMMENT '用户名',
  `tablename` varchar(100) DEFAULT NULL COMMENT '表名',
  `role` varchar(100) DEFAULT NULL COMMENT '角色',
  `token` varchar(255) NOT NULL COMMENT '密码',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '新增时间',
  `expiratedtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '过期时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8 COMMENT='token表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `token`
--

LOCK TABLES `token` WRITE;
/*!40000 ALTER TABLE `token` DISABLE KEYS */;
INSERT INTO `token` VALUES (1,1,'admin','users','管理员','06gq99k3c7bpe016rgz4r1un16voqq0v','2025-12-24 09:11:17','2025-12-24 10:11:17');
/*!40000 ALTER TABLE `token` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `users`
--

DROP TABLE IF EXISTS `users`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `users` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `username` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '用户名',
  `password` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '密码',
  `role` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '管理员' COMMENT '角色',
  `image` longtext COLLATE utf8mb4_unicode_ci COMMENT '头像',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='管理员';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `users`
--

LOCK TABLES `users` WRITE;
/*!40000 ALTER TABLE `users` DISABLE KEYS */;
INSERT INTO `users` VALUES (1,'2025-12-24 09:08:45','admin','admin','管理员','upload/image1.jpg');
/*!40000 ALTER TABLE `users` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `yonghu`
--

DROP TABLE IF EXISTS `yonghu`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `yonghu` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `zhanghao` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '账号',
  `xingming` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '姓名',
  `mima` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '密码',
  `xingbie` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '性别',
  `lianxifangshi` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '联系方式',
  `youxiang` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '邮箱',
  `touxiang` longtext COLLATE utf8mb4_unicode_ci COMMENT '头像',
  `status` int(11) DEFAULT '0' COMMENT '状态',
  PRIMARY KEY (`id`),
  UNIQUE KEY `zhanghao` (`zhanghao`),
  KEY `yonghu_61kz` (`zhanghao`,`xingming`)
) ENGINE=InnoDB AUTO_INCREMENT=19 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `yonghu`
--

LOCK TABLES `yonghu` WRITE;
/*!40000 ALTER TABLE `yonghu` DISABLE KEYS */;
INSERT INTO `yonghu` VALUES (11,'2025-12-24 09:08:45','006','赵静','123456','女','13466667776','773890001@qq.com','upload/yonghu_touxiang1.jpg',0),(12,'2025-12-24 09:08:45','012','胡燕','123456','女','15833344442','773890002@qq.com','upload/yonghu_touxiang2.jpg',0),(13,'2025-12-24 09:08:45','014','高婷','123456','女','15655566664','773890003@qq.com','upload/yonghu_touxiang3.jpg',0),(14,'2025-12-24 09:08:45','004','王丽','123456','女','13644445554','773890004@qq.com','upload/yonghu_touxiang4.jpg',0),(15,'2025-12-24 09:08:45','003','张伟','123456','男','13733334443','773890005@qq.com','upload/yonghu_touxiang5.jpg',0),(16,'2025-12-24 09:08:45','009','郑明','123456','男','13199990009','773890006@qq.com','upload/yonghu_touxiang6.jpg',0),(17,'2025-12-24 09:08:45','008','吴婷','123456','女','13288889998','773890007@qq.com','upload/yonghu_touxiang7.jpg',0),(18,'2025-12-24 09:08:45','013','林达','123456','男','15744455553','773890008@qq.com','upload/yonghu_touxiang8.jpg',0);
/*!40000 ALTER TABLE `yonghu` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `youxigonglve`
--

DROP TABLE IF EXISTS `youxigonglve`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `youxigonglve` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `biaoti` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '标题',
  `neirong` longtext COLLATE utf8mb4_unicode_ci COMMENT '内容',
  `tupian` longtext COLLATE utf8mb4_unicode_ci COMMENT '图片',
  `shipin` longtext COLLATE utf8mb4_unicode_ci COMMENT '视频',
  `fabushijian` datetime DEFAULT NULL COMMENT '发布时间',
  `zhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '账号',
  `xingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '姓名',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '审核回复',
  `thumbsupnum` int(11) DEFAULT '0' COMMENT '赞',
  `crazilynum` int(11) DEFAULT '0' COMMENT '踩',
  `clicknum` int(11) DEFAULT '0' COMMENT '点击次数',
  `discussnum` int(11) DEFAULT '0' COMMENT '评论数',
  `storeupnum` int(11) DEFAULT '0' COMMENT '收藏数',
  PRIMARY KEY (`id`),
  KEY `zhanghao` (`zhanghao`,`xingming`),
  CONSTRAINT `youxigonglve_ibfk_1` FOREIGN KEY (`zhanghao`, `xingming`) REFERENCES `yonghu` (`zhanghao`, `xingming`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='游戏攻略';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `youxigonglve`
--

LOCK TABLES `youxigonglve` WRITE;
/*!40000 ALTER TABLE `youxigonglve` DISABLE KEYS */;
INSERT INTO `youxigonglve` VALUES (1,'2025-12-24 09:08:45','和平精英','存活至最后夺冠','upload/youxigonglve_tupian1.jpg,upload/youxigonglve_tupian2.jpg,upload/youxigonglve_tupian3.jpg','','2025-12-24 17:08:45','006','赵静','是','',1,1,1,0,1),(2,'2025-12-24 09:08:45','拳皇15','晋级格斗大赛夺冠','upload/youxigonglve_tupian2.jpg,upload/youxigonglve_tupian3.jpg,upload/youxigonglve_tupian4.jpg','','2025-12-24 17:08:45','012','胡燕','是','',2,2,2,0,2),(3,'2025-12-24 09:08:45','原神','寻找失散的亲人','upload/youxigonglve_tupian3.jpg,upload/youxigonglve_tupian4.jpg,upload/youxigonglve_tupian5.jpg','','2025-12-24 17:08:45','014','高婷','是','',3,3,3,0,3),(4,'2025-12-24 09:08:45','鬼泣5','阻止魔界入侵人间','upload/youxigonglve_tupian4.jpg,upload/youxigonglve_tupian5.jpg,upload/youxigonglve_tupian6.jpg','','2025-12-24 17:08:45','004','王丽','是','',4,4,4,0,4),(5,'2025-12-24 09:08:45','哈利波特：魔法觉醒','完成霍格沃茨学业','upload/youxigonglve_tupian5.jpg,upload/youxigonglve_tupian6.jpg,upload/youxigonglve_tupian7.jpg','','2025-12-24 17:08:45','003','张伟','是','',5,5,5,0,5),(6,'2025-12-24 09:08:45','幻塔','探索艾达星解谜','upload/youxigonglve_tupian6.jpg,upload/youxigonglve_tupian7.jpg,upload/youxigonglve_tupian8.jpg','','2025-12-24 17:08:45','009','郑明','是','',6,6,6,0,6),(7,'2025-12-24 09:08:45','王者荣耀','摧毁敌方水晶','upload/youxigonglve_tupian7.jpg,upload/youxigonglve_tupian8.jpg,upload/youxigonglve_tupian1.jpg','','2025-12-24 17:08:45','008','吴婷','是','',7,7,8,0,7),(8,'2025-12-24 09:08:45','使命召唤：现代战争2','粉碎恐怖组织阴谋','upload/youxigonglve_tupian8.jpg,upload/youxigonglve_tupian1.jpg,upload/youxigonglve_tupian2.jpg','','2025-12-24 17:08:45','013','林达','是','',8,8,8,0,8);
/*!40000 ALTER TABLE `youxigonglve` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `youxileixing`
--

DROP TABLE IF EXISTS `youxileixing`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `youxileixing` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `youxileixing` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '游戏类型',
  PRIMARY KEY (`id`),
  UNIQUE KEY `youxileixing` (`youxileixing`),
  KEY `youxileixing_3306` (`youxileixing`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='游戏类型';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `youxileixing`
--

LOCK TABLES `youxileixing` WRITE;
/*!40000 ALTER TABLE `youxileixing` DISABLE KEYS */;
INSERT INTO `youxileixing` VALUES (1,'2025-12-24 09:08:45','休闲'),(2,'2025-12-24 09:08:45','模拟'),(3,'2025-12-24 09:08:45','解谜'),(4,'2025-12-24 09:08:45','体育'),(5,'2025-12-24 09:08:45','多人竞技'),(6,'2025-12-24 09:08:45','竞速'),(7,'2025-12-24 09:08:45','策略'),(8,'2025-12-24 09:08:45','游戏类型8');
/*!40000 ALTER TABLE `youxileixing` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `youxisaishi`
--

DROP TABLE IF EXISTS `youxisaishi`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `youxisaishi` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `saishimingcheng` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '赛事名称',
  `saishineirong` longtext COLLATE utf8mb4_unicode_ci COMMENT '赛事内容',
  `bisaididian` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '比赛地点',
  `bisaishijian` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '比赛时间',
  `saishitupian` longtext COLLATE utf8mb4_unicode_ci COMMENT '赛事图片',
  `faburiqi` date DEFAULT NULL COMMENT '发布日期',
  `discussnum` int(11) DEFAULT '0' COMMENT '评论数',
  `storeupnum` int(11) DEFAULT '0' COMMENT '收藏数',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='游戏赛事';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `youxisaishi`
--

LOCK TABLES `youxisaishi` WRITE;
/*!40000 ALTER TABLE `youxisaishi` DISABLE KEYS */;
INSERT INTO `youxisaishi` VALUES (1,'2025-12-24 09:08:45','像素冒险王','以“关卡闯关+道具收集”为核心，面向手机端青少年用户，采用“免费内购”模式。短期：迭代v260版本，新增10个主题关卡（森林、洞穴、太空）与5类特色道具（加速、护盾、双倍收集）；中期：优化像素画风细节，加入角色皮肤解锁系统；长期：搭建关卡排行榜与好友挑战机制，内购道具聚焦“关卡助力+外观装饰”，通过限时活动（如像素嘉年华）提升青少年用户活跃度与付费意愿。','比赛地点1','比赛时间1','upload/youxisaishi_像素冒险王1.jpg,upload/youxisaishi_像素冒险王2.jpg,upload/youxisaishi_像素冒险王3.jpg','2025-12-24',0,1),(2,'2025-12-24 09:08:45','烹饪大师','：以“菜谱解锁+餐厅经营”为核心，面向手机端女性玩家，采用“免费广告”盈利模式。短期：更新v360版本菜谱品类（中餐、西餐、甜品），优化餐厅装修与运营系统；中期：加入社交互动（好友餐厅互访、美食分享）；长期：接入美食、厨具类广告投放，推出“广告解锁高级菜谱、餐厅装饰”功能，打造女性向美食经营社群，提升用户留存与广告变现效率。','比赛地点2','比赛时间2','upload/youxisaishi_烹饪大师1.jpg,upload/youxisaishi_烹饪大师2.jpg,upload/youxisaishi_烹饪大师3.jpg','2025-12-24',0,2),(3,'2025-12-24 09:08:45','恐怖医院','核心玩法“密室逃脱+剧情推理”，覆盖PC+主机端，面向成年玩家，采用“付费下载”模式。上线后优化：更新v150版本剧情分支（多结局设定），强化恐怖氛围营造（音效、光影、场景互动）；长期：推出DLC新密室（如医院地下室、废弃病房），搭建玩家剧情讨论社群，通过付费下载+剧情扩展包实现盈利，聚焦“沉浸式解谜”核心体验。','比赛地点3','比赛时间3','upload/youxisaishi_恐怖医院1.jpg,upload/youxisaishi_恐怖医院2.jpg,upload/youxisaishi_恐怖医院3.jpg','2025-12-24',0,3),(4,'2025-12-24 09:08:45','足球经理2024','核心玩法“球队管理+比赛模拟”，覆盖PC+主机端，面向体育爱好者，采用“买断制”预售模式。预售阶段：公布核心球队授权（五大联赛、国家队），开放预购专属福利（自定义球队徽章、初始资金加成）；上线阶段：优化v570版本AI战术逻辑与球员成长系统，支持全球多语言；长期：推出赛季更新DLC（球员转会数据、新赛事模式），强化体育爱好者社群运营（战队排名、战术分享）。','比赛地点4','比赛时间4','upload/youxisaishi_足球经理20241.jpg,upload/youxisaishi_足球经理20242.jpg,upload/youxisaishi_足球经理20243.jpg','2025-12-24',0,4),(5,'2025-12-24 09:08:45','城市建造大师','核心玩法“城市建设+政策制定”，覆盖PC+主机端，面向全年龄段用户，采用“买断制”收费。测试阶段：收集城市建设操作便捷性、政策影响反馈，优化经济系统平衡；预上线阶段：更新v450版本建筑品类（住宅、商业、工业、景观），完善政策体系（税收、环保、交通）；上线阶段：推出“城市排行榜、好友城市互访”玩法，通过买断制+付费DLC（特色建筑、主题城市）实现盈利，打造全年龄段喜爱的模拟建造产品。','比赛地点5','比赛时间5','upload/youxisaishi_城市建造大师1.jpg,upload/youxisaishi_城市建造大师2.jpg,upload/youxisaishi_城市建造大师3.jpg','2025-12-24',0,5),(6,'2025-12-24 09:08:45','农场大作战','核心玩法“实时对战+资源抢夺”，面向手机端全年龄段用户，采用“免费内购”模式。短期：更新v310版本对战地图（农场、牧场、果园），优化资源产出与抢夺平衡；中期：加入战队系统与赛季排位赛，提升竞技性；长期：内购聚焦“对战道具、战队徽章、外观装饰”，通过每日任务、周末赛事拉动付费，维持实时对战的用户热度，打造全年龄段喜爱的多人竞技产品。','比赛地点6','比赛时间6','upload/youxisaishi_农场大作战1.jpg,upload/youxisaishi_农场大作战2.jpg,upload/youxisaishi_农场大作战3.jpg','2025-12-24',0,6),(7,'2025-12-24 09:08:45','赛车极限挑战','聚焦“多人联机漂移竞技”核心，覆盖主机+手机双端，面向青少年用户，采用“买断制”收费。测试阶段：收集联机稳定性、漂移操作手感反馈，修复卡顿与BUG；预上线阶段：优化中英日韩多语言本地化，打造3类特色赛道（城市、山地、沙漠）与5款专属赛车；上线阶段：联合游戏主播开展漂移挑战赛，推出“买断制+DLC赛道包”组合，强化青少年用户社群运营（如排行榜、车队系统）','比赛地点7','比赛时间7','upload/youxisaishi_赛车极限挑战1.jpg,upload/youxisaishi_赛车极限挑战2.jpg,upload/youxisaishi_赛车极限挑战3.jpg','2025-12-24',0,7),(8,'2025-12-24 09:08:45','星际战舰','核心玩法“舰队指挥+星际战争”，覆盖PC+主机端，面向硬核玩家，采用“付费下载”模式。上线后阶段一：更新v201版本舰队指挥系统（战术部署、船员管理），新增星际战场（星系、星云、黑洞）；阶段二：推出硬核PVP对战（舰队争霸赛）与高难度PVE副本（星际远征）；阶段三：通过付费DLC新增舰队蓝图、专属战术，强化“硬核策略”标签，吸引硬核玩家深度参与，实现付费下载后的持续盈利。','比赛地点8','比赛时间8','upload/youxisaishi_星际战舰1.jpg,upload/youxisaishi_星际战舰2.jpg,upload/youxisaishi_星际战舰3.jpg','2025-12-24',0,8);
/*!40000 ALTER TABLE `youxisaishi` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `youxishipin`
--

DROP TABLE IF EXISTS `youxishipin`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `youxishipin` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `shipinbiaoti` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '视频标题',
  `shipinleixing` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '视频类型',
  `shipinjianjie` longtext COLLATE utf8mb4_unicode_ci COMMENT '视频简介',
  `shipinneirong` longtext COLLATE utf8mb4_unicode_ci COMMENT '视频内容',
  `shipinfengmian` longtext COLLATE utf8mb4_unicode_ci COMMENT '视频封面',
  `fabushijian` datetime DEFAULT NULL COMMENT '发布时间',
  `zhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '账号',
  `xingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '姓名',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '审核回复',
  `thumbsupnum` int(11) DEFAULT '0' COMMENT '赞',
  `crazilynum` int(11) DEFAULT '0' COMMENT '踩',
  `discussnum` int(11) DEFAULT '0' COMMENT '评论数',
  `storeupnum` int(11) DEFAULT '0' COMMENT '收藏数',
  PRIMARY KEY (`id`),
  KEY `shipinleixing` (`shipinleixing`),
  KEY `zhanghao` (`zhanghao`,`xingming`),
  CONSTRAINT `youxishipin_ibfk_1` FOREIGN KEY (`shipinleixing`) REFERENCES `shipinleixing` (`shipinleixing`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `youxishipin_ibfk_2` FOREIGN KEY (`zhanghao`, `xingming`) REFERENCES `yonghu` (`zhanghao`, `xingming`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='游戏视频';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `youxishipin`
--

LOCK TABLES `youxishipin` WRITE;
/*!40000 ALTER TABLE `youxishipin` DISABLE KEYS */;
INSERT INTO `youxishipin` VALUES (1,'2025-12-24 09:08:45','像素冒险王','休闲','关卡闯关道具收集','','upload/youxishipin_像素冒险王1.jpg,upload/youxishipin_像素冒险王2.jpg,upload/youxishipin_像素冒险王3.jpg','2025-12-24 17:08:45','006','赵静','是','',1,1,0,1),(2,'2025-12-24 09:08:45','烹饪大师','模拟','菜谱解锁餐厅经营','','upload/youxishipin_烹饪大师1.jpg,upload/youxishipin_烹饪大师2.jpg,upload/youxishipin_烹饪大师3.jpg','2025-12-24 17:08:45','012','胡燕','是','',2,2,0,2),(3,'2025-12-24 09:08:45','恐怖医院','解谜','密室逃脱剧情推理','','upload/youxishipin_恐怖医院1.jpg,upload/youxishipin_恐怖医院2.jpg,upload/youxishipin_恐怖医院3.jpg','2025-12-24 17:08:45','014','高婷','是','',3,3,0,3),(4,'2025-12-24 09:08:45','足球经理2024','体育','球队管理比赛模拟','','upload/youxishipin_足球经理20241.jpg,upload/youxishipin_足球经理20242.jpg,upload/youxishipin_足球经理20243.jpg','2025-12-24 17:08:45','004','王丽','是','',4,4,0,4),(5,'2025-12-24 09:08:45','城市建造大师','模拟','城市建设政策制定','','upload/youxishipin_城市建造大师1.jpg,upload/youxishipin_城市建造大师2.jpg,upload/youxishipin_城市建造大师3.jpg','2025-12-24 17:08:45','003','张伟','是','',5,5,0,5),(6,'2025-12-24 09:08:45','农场大作战','多人竞技','实时对战资源抢夺','','upload/youxishipin_农场大作战1.jpg,upload/youxishipin_农场大作战2.jpg,upload/youxishipin_农场大作战3.jpg','2025-12-24 17:08:45','009','郑明','是','',6,6,0,6),(7,'2025-12-24 09:08:45','赛车极限挑战','竞速','多人联机漂移竞技','','upload/youxishipin_赛车极限挑战1.jpg,upload/youxishipin_赛车极限挑战2.jpg,upload/youxishipin_赛车极限挑战3.jpg','2025-12-24 17:08:45','008','吴婷','是','',7,7,0,7),(8,'2025-12-24 09:08:45','星际战舰','策略','舰队指挥星际战争','','upload/youxishipin_星际战舰1.jpg,upload/youxishipin_星际战舰2.jpg,upload/youxishipin_星际战舰3.jpg','2025-12-24 17:08:45','013','林达','是','',8,8,0,8);
/*!40000 ALTER TABLE `youxishipin` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-01-08 16:28:43
