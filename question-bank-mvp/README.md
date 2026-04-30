# Question Bank MVP

一个基于 `Quarkus + H2` 的可运行题库后端演示版，覆盖：

- 题库管理
- 知识点树管理
- 题目绑定知识点
- 简单智能组卷

## 启动

要求：

- Java 17
- Maven 3.6+

开发模式启动：

```bash
mvn quarkus:dev
```

打包运行：

```bash
mvn package
java -jar target/quarkus-app/quarkus-run.jar
```

## 访问地址

- 健康检查：`http://localhost:8080/api/health`
- Swagger UI：`http://localhost:8080/swagger`
- OpenAPI：`http://localhost:8080/openapi`

## 主要接口

- `POST /api/knowledge-points`
- `GET /api/knowledge-points/tree`
- `POST /api/questions`
- `GET /api/questions`
- `GET /api/questions/{id}`
- `POST /api/questions/{id}/knowledge-points`
- `POST /api/papers/compose`
- `GET /api/papers/demo`

## 演示建议

1. 先打开 `/swagger` 查看接口。
2. 调用 `/api/knowledge-points/tree` 展示知识点树。
3. 调用 `/api/questions` 展示已有题目。
4. 调用 `/api/papers/compose` 生成一份函数基础卷。

## 说明

这是单体 MVP，用于演示题库、知识点和简单组卷闭环。它刻意没有实现多租户、RBAC、审核发布流、Neo4j 图谱投影、Outbox 和文件服务，这些是后续可扩展方向。
