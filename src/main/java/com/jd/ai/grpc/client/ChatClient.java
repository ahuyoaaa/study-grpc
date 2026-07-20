package com.jd.ai.grpc.client;

import com.jd.ai.grpc.proto.BulkSendSummary;
import com.jd.ai.grpc.proto.ChatMessage;
import com.jd.ai.grpc.proto.ChatServiceGrpc;
import com.jd.ai.grpc.proto.HistoryRequest;
import com.jd.ai.grpc.proto.LoginRequest;
import com.jd.ai.grpc.proto.LoginResponse;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.stub.StreamObserver;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/**
 * gRPC 客户端演示，依次跑四种调用模式，方便对比它们的编码差异。
 *
 * 学习点：
 *  - BlockingStub 只能用于「一元 / 服务端流」。因为客户端流 / 双向流必须异步（客户端要主动 onNext）。
 *  - AsyncStub 可以做全部四种，但一元/服务端流用 blocking 更简单。
 *  - Channel 全局共享一份即可，别每次调用新建。
 */
public class ChatClient {

    public static void main(String[] args) throws InterruptedException {
        ManagedChannel channel = ManagedChannelBuilder
                .forAddress("localhost", 50051)
                .usePlaintext()      // 学习环境不启用 TLS
                .build();

        try {
            ChatServiceGrpc.ChatServiceBlockingStub blockingStub = ChatServiceGrpc.newBlockingStub(channel);
            ChatServiceGrpc.ChatServiceStub asyncStub = ChatServiceGrpc.newStub(channel);

            demoUnary(blockingStub);
            demoServerStreaming(blockingStub);
            demoClientStreaming(asyncStub);
            demoBidiStreaming(asyncStub);

        } finally {
            channel.shutdown().awaitTermination(5, TimeUnit.SECONDS);
        }
    }

    // ---- 1. 一元 ----
    private static void demoUnary(ChatServiceGrpc.ChatServiceBlockingStub stub) {
        System.out.println("\n===== [1] Unary: login =====");
        LoginResponse resp = stub.login(LoginRequest.newBuilder()
                .setUserName("alice")
                .build());
        System.out.println("sessionId=" + resp.getSessionId() + ", welcome=" + resp.getWelcome());
    }

    // ---- 2. 服务端流 ----
    private static void demoServerStreaming(ChatServiceGrpc.ChatServiceBlockingStub stub) {
        System.out.println("\n===== [2] ServerStreaming: subscribeHistory =====");
        // BlockingStub 对服务端流返回 Iterator，同步遍历即可
        stub.subscribeHistory(HistoryRequest.newBuilder()
                        .setRoom("room-1")
                        .setLimit(3)
                        .build())
                .forEachRemaining(msg ->
                        System.out.println("收到历史: " + msg.getContent()));
    }

    // ---- 3. 客户端流 ----
    private static void demoClientStreaming(ChatServiceGrpc.ChatServiceStub stub) throws InterruptedException {
        System.out.println("\n===== [3] ClientStreaming: bulkSend =====");
        CountDownLatch done = new CountDownLatch(1);

        // 客户端流：先拿到 requestObserver，客户端主动往里塞消息
        StreamObserver<ChatMessage> requestObserver = stub.bulkSend(new StreamObserver<BulkSendSummary>() {
            @Override
            public void onNext(BulkSendSummary summary) {
                System.out.println("服务端汇总: 收到 " + summary.getReceivedCount() + " 条");
            }

            @Override
            public void onError(Throwable t) {
                System.err.println("客户端流错误: " + t.getMessage());
                done.countDown();
            }

            @Override
            public void onCompleted() {
                done.countDown();
            }
        });

        for (int i = 1; i <= 5; i++) {
            requestObserver.onNext(ChatMessage.newBuilder()
                    .setUser("alice")
                    .setRoom("room-1")
                    .setContent("批量消息-" + i)
                    .setTimestamp(System.currentTimeMillis())
                    .build());
        }
        requestObserver.onCompleted();   // 告诉服务端「我发完了」

        done.await(5, TimeUnit.SECONDS);
    }

    // ---- 4. 双向流 ----
    private static void demoBidiStreaming(ChatServiceGrpc.ChatServiceStub stub) throws InterruptedException {
        System.out.println("\n===== [4] BidiStreaming: chat =====");
        CountDownLatch done = new CountDownLatch(1);

        StreamObserver<ChatMessage> requestObserver = stub.chat(new StreamObserver<ChatMessage>() {
            @Override
            public void onNext(ChatMessage msg) {
                // 服务端广播回来的消息（包含自己发的，因为服务端 for-each 所有在线连接）
                System.out.println("[广播] " + msg.getUser() + ": " + msg.getContent());
            }

            @Override
            public void onError(Throwable t) {
                System.err.println("双向流错误: " + t.getMessage());
                done.countDown();
            }

            @Override
            public void onCompleted() {
                done.countDown();
            }
        });

        // 模拟聊天：连发 3 条
        for (int i = 1; i <= 3; i++) {
            requestObserver.onNext(ChatMessage.newBuilder()
                    .setUser("alice")
                    .setRoom("room-1")
                    .setContent("hello " + i)
                    .setTimestamp(System.currentTimeMillis())
                    .build());
            Thread.sleep(300);   // 稍等一下，让服务端广播回来
        }
        requestObserver.onCompleted();

        done.await(5, TimeUnit.SECONDS);
    }
}
