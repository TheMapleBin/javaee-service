# javaee-service

基于 Spring Boot 的微服务架构后端项目。

## 技术栈

- **Java 21**
- **Spring Boot** 4.0.6
- **Spring Cloud Gateway** (WebMVC) — API 网关
- **Nacos** — 服务注册与发现
- **MyBatis-Flex** — ORM 持久层
- **MapStruct** — 对象映射
- **MinIO** — 文件存储
- **JWT** — 身份认证
- **Docker** — 容器化部署

## 模块结构

```
javaee-service/
├── gateway-service/    # API 网关（路由、鉴权、过滤器）
├── file-service/       # 文件服务（MinIO 文件上传/下载）
│   ├── file-api        #   Feign 接口定义
│   └── file-svc        #   服务实现
└── tms-service/        # 运输管理系统
    ├── common/         #   公共模块（API 响应、分页、异常处理）
    ├── database/       #   数据库配置（MyBatis-Flex）
    ├── user-api/       #   用户服务 Feign 接口
    ├── user-svc/       #   用户服务（用户、角色、司机、员工管理）
    ├── order-api/      #   订单服务 Feign 接口
    ├── order-svc/      #   订单服务（订单、运单管理）
    ├── logistics-svc/  #   物流服务（物流记录追踪）
    └── system-svc/     #   系统服务（站点、仓库管理）
```

## 快速开始

### 环境要求

- JDK 21+
- Maven 3.8+
- Docker（可选）

### 构建项目

```bash
mvn clean package -DskipTests
```

### 构建 Docker 镜像

各服务模块下均包含 `Dockerfile`，可独立构建镜像：

```bash
docker build -t gateway-service ./gateway-service
docker build -t file-service ./file-service/file-svc
docker build -t logistics-svc ./tms-service/logistics-svc
```
