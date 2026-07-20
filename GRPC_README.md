# gRPC 学习用例（Java + Maven，聊天室场景）

一个覆盖 gRPC **四种调用模式**的最小可运行示例，用于本地学习。

## 目录结构

```
src/main/proto/chat.proto                       # 服务与消息定义
src/main/java/com/jd/ai/grpc/
    server/ChatServer.java                       # 启动 gRPC Server
    server/ChatServiceImpl.java                  # 四种模式的服务端实现
    client/ChatClient.java                       # 依次演示四种模式的客户端
pom-grpc.xml                                     # 独立 Maven 构建描述
```

## 四种调用模式

| 模式 | RPC 方法 | 场景 |
|------|---------|------|
| Unary（一元）| `Login` | 登录：一问一答 |
| Server Streaming（服务端流）| `SubscribeHistory` | 推送历史消息 |
| Client Streaming（客户端流）| `BulkSend` | 批量上传消息 |
| Bidirectional Streaming（双向流）| `Chat` | 聊天室广播 |

## 运行步骤

```bash
# 1. 编译（会自动跑 protoc 生成 Java 代码）
mvn -f pom-grpc.xml clean compile

# 2. 启动 Server（保持终端不关）
mvn -f pom-grpc.xml exec:java -Dexec.mainClass=com.jd.ai.grpc.server.ChatServer

# 3. 另开一个终端跑 Client
mvn -f pom-grpc.xml exec:java -Dexec.mainClass=com.jd.ai.grpc.client.ChatClient
```

## 学习顺序建议

1. 打开 `chat.proto` 看 4 个 `rpc` 定义 —— 注意 `stream` 关键字出现的位置。
2. 打开 `ChatServiceImpl.java`，对比 4 个方法的签名和返回值。
3. 打开 `ChatClient.java`，对比 `BlockingStub` 和 `AsyncStub` 的差别。
4. 想扩展就改 `.proto`、重新 `mvn compile`，protoc 会自动重生 Java 类。
