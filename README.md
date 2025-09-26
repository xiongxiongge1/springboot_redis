# Spring Boot Redis Demo

本项目是一个基于Spring Boot和Redis的示例项目，演示了Redis在分布式系统中的常见应用场景，包括分布式锁、事务操作等。
所有的功能均有测试用例，可以自行运行
## 功能特性

### 1. Redis基础配置
- Redis连接配置
- RedisTemplate自定义序列化配置
- Redis连接池配置

### 2. 分布式锁实现
- 基于Redis的分布式锁服务
- 支持可重入锁
- 自动过期机制防止死锁

### 3. Redis事务操作
- 原子性转账操作示例
- Watch/Multi/Exec事务模式
- 余额不足检测与事务回滚

## 技术栈

- Spring Boot 2.x
- Spring Data Redis
- Redis
- Maven

## 环境要求

- JDK 8+
- Redis 3.0+
- Maven 3.6+

## 快速开始

### 1. 环境准备

确保已安装并运行Redis服务：

### 2. 配置修改

在 `application.yml` 中配置Redis连接信息：
### 3. 构建和运行


