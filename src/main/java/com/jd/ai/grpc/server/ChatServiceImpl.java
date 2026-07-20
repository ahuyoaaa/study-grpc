package com.jd.ai.grpc.server;

import com.jd.ai.grpc.proto.BulkSendSummary;
import com.jd.ai.grpc.proto.ChatMessage;
import com.jd.ai.grpc.proto.ChatServiceGrpc;
import com.jd.ai.grpc.proto.HistoryRequest;
import com.jd.ai.grpc.proto.LoginRequest;
import com.jd.ai.grpc.proto.LoginResponse;
import io.grpc.stub.StreamObserver;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * ChatService 的实现类，覆盖 gRPC 的四种调用模式。
 *
 * 关键点：
 *  - 一元调用：像普通函数，用 onNext + onCompleted 结束。
 *  - 服务端流：多次 onNext，最后 onCompleted。
 *  - 客户端流：返回值是一个 StreamObserver，客户端每发一次触发一次 onNext。
 *  - 双向流：同样返回 StreamObserver，但服务端也可以随时向 responseObserver 推消息。
 *
 * 注意：responseObserver.onNext/onCompleted 不是线程安全的，
 *      如果在多线程里推消息，需要加锁（本例双向流用 synchronized 简单处理）。
 */
public class ChatServiceImpl extends ChatServiceGrpc.ChatServiceImplBase {

    // 保存所有在线连接，用于双向流广播（学习用，实际项目请按 room 分组）
    private final List<StreamObserver<ChatMessage>> onlineClients = new CopyOnWriteArrayList<>();

    // ============ 1. 一元调用 ============
    @Override
    public void login(LoginRequest request, StreamObserver<LoginResponse> responseObserver) {
        System.out.println("[Server][Unary] 用户登录: " + request.getUserName());

        LoginResponse response = LoginResponse.newBuilder()
                .setSessionId(UUID.randomUUID().toString())
                .setWelcome("欢迎 " + request.getUserName() + " 加入聊天室")
                .build();

        responseObserver.onNext(response);   // 发一个响应
        responseObserver.onCompleted();      // 结束调用
    }

    // ============ 2. 服务端流 ============
    @Override
    public void subscribeHistory(HistoryRequest request, StreamObserver<ChatMessage> responseObserver) {
        System.out.println("[Server][ServerStream] 订阅历史，room=" + request.getRoom()
                + " limit=" + request.getLimit());

        // 模拟从数据库取历史消息，循环推送
        int limit = Math.max(1, request.getLimit());
        for (int i = 1; i <= limit; i++) {
            ChatMessage msg = ChatMessage.newBuilder()
                    .setUser("history-bot")
                    .setRoom(request.getRoom())
                    .setContent("历史消息 #" + i)
                    .setTimestamp(System.currentTimeMillis())
                    .build();
            responseObserver.onNext(msg);    // 多次 onNext，客户端会收到多条
            try {
                Thread.sleep(200);            // 模拟延迟，便于观察流式效果
            } catch (InterruptedException ignored) {}
        }
        responseObserver.onCompleted();
    }

    // ============ 3. 客户端流 ============
    @Override
    public StreamObserver<ChatMessage> bulkSend(StreamObserver<BulkSendSummary> responseObserver) {
        System.out.println("[Server][ClientStream] 开始接收批量消息");

        return new StreamObserver<ChatMessage>() {
            int count = 0;
            long first = 0L;
            long last = 0L;

            @Override
            public void onNext(ChatMessage msg) {
                // 客户端每发一条，这里触发一次
                count++;
                if (first == 0L) first = msg.getTimestamp();
                last = msg.getTimestamp();
                System.out.println("[Server][ClientStream] 收到: " + msg.getContent());
            }

            @Override
            public void onError(Throwable t) {
                System.err.println("[Server][ClientStream] 出错: " + t.getMessage());
            }

            @Override
            public void onCompleted() {
                // 客户端发完了（调用了 onCompleted），此时服务端汇总并返回一个响应
                BulkSendSummary summary = BulkSendSummary.newBuilder()
                        .setReceivedCount(count)
                        .setFirstTimestamp(first)
                        .setLastTimestamp(last)
                        .build();
                responseObserver.onNext(summary);
                responseObserver.onCompleted();
                System.out.println("[Server][ClientStream] 汇总完毕，共 " + count + " 条");
            }
        };
    }

    // ============ 4. 双向流 ============
    @Override
    public StreamObserver<ChatMessage> chat(StreamObserver<ChatMessage> responseObserver) {
        System.out.println("[Server][BiStream] 新连接接入，当前在线=" + (onlineClients.size() + 1));
        onlineClients.add(responseObserver);

        return new StreamObserver<ChatMessage>() {
            @Override
            public void onNext(ChatMessage msg) {
                System.out.println("[Server][BiStream] " + msg.getUser() + " 说: " + msg.getContent());
                // 广播给所有在线连接
                for (StreamObserver<ChatMessage> client : onlineClients) {
                    // onNext 不是线程安全，简单加锁避免并发写
                    synchronized (client) {
                        try {
                            client.onNext(msg);
                        } catch (Exception e) {
                            // 客户端已断开，忽略
                        }
                    }
                }
            }

            @Override
            public void onError(Throwable t) {
                System.err.println("[Server][BiStream] 客户端错误: " + t.getMessage());
                onlineClients.remove(responseObserver);
            }

            @Override
            public void onCompleted() {
                System.out.println("[Server][BiStream] 客户端离开");
                onlineClients.remove(responseObserver);
                responseObserver.onCompleted();
            }
        };
    }
}
