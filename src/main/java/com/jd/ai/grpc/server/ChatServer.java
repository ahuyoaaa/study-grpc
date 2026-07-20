package com.jd.ai.grpc.server;

import io.grpc.Server;
import io.grpc.ServerBuilder;

import java.io.IOException;

/**
 * gRPC 服务端启动入口。
 *
 * 学习点：
 *  1. gRPC 用 Netty 作为传输层（这里用 grpc-netty-shaded 打包好的版本，避免 Netty 冲突）。
 *  2. 一个 Server 可以注册多个 Service；这里只注册 ChatServiceImpl。
 *  3. 需要调用 awaitTermination() 阻塞主线程，否则进程会退出。
 */
public class ChatServer {

    private static final int PORT = 50051;

    public static void main(String[] args) throws IOException, InterruptedException {
        Server server = ServerBuilder
                .forPort(PORT)
                .addService(new ChatServiceImpl())
                .build()
                .start();

        System.out.println("[Server] gRPC 服务已启动，监听端口 " + PORT);

        // 优雅关闭：Ctrl+C 时关掉 server
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.out.println("[Server] 收到关闭信号，正在停止...");
            server.shutdown();
            System.out.println("[Server] 已停止");
        }));

        // 阻塞主线程直到 server 被终止
        server.awaitTermination();
    }
}
