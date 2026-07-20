package com.jd.ai.grpc.proto;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * 聊天服务：一次覆盖 gRPC 的四种调用模式，方便学习对比
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.58.0)",
    comments = "Source: chat.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class ChatServiceGrpc {

  private ChatServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "chat.ChatService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.jd.ai.grpc.proto.LoginRequest,
      com.jd.ai.grpc.proto.LoginResponse> getLoginMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Login",
      requestType = com.jd.ai.grpc.proto.LoginRequest.class,
      responseType = com.jd.ai.grpc.proto.LoginResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.jd.ai.grpc.proto.LoginRequest,
      com.jd.ai.grpc.proto.LoginResponse> getLoginMethod() {
    io.grpc.MethodDescriptor<com.jd.ai.grpc.proto.LoginRequest, com.jd.ai.grpc.proto.LoginResponse> getLoginMethod;
    if ((getLoginMethod = ChatServiceGrpc.getLoginMethod) == null) {
      synchronized (ChatServiceGrpc.class) {
        if ((getLoginMethod = ChatServiceGrpc.getLoginMethod) == null) {
          ChatServiceGrpc.getLoginMethod = getLoginMethod =
              io.grpc.MethodDescriptor.<com.jd.ai.grpc.proto.LoginRequest, com.jd.ai.grpc.proto.LoginResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Login"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.jd.ai.grpc.proto.LoginRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.jd.ai.grpc.proto.LoginResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ChatServiceMethodDescriptorSupplier("Login"))
              .build();
        }
      }
    }
    return getLoginMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.jd.ai.grpc.proto.HistoryRequest,
      com.jd.ai.grpc.proto.ChatMessage> getSubscribeHistoryMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SubscribeHistory",
      requestType = com.jd.ai.grpc.proto.HistoryRequest.class,
      responseType = com.jd.ai.grpc.proto.ChatMessage.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<com.jd.ai.grpc.proto.HistoryRequest,
      com.jd.ai.grpc.proto.ChatMessage> getSubscribeHistoryMethod() {
    io.grpc.MethodDescriptor<com.jd.ai.grpc.proto.HistoryRequest, com.jd.ai.grpc.proto.ChatMessage> getSubscribeHistoryMethod;
    if ((getSubscribeHistoryMethod = ChatServiceGrpc.getSubscribeHistoryMethod) == null) {
      synchronized (ChatServiceGrpc.class) {
        if ((getSubscribeHistoryMethod = ChatServiceGrpc.getSubscribeHistoryMethod) == null) {
          ChatServiceGrpc.getSubscribeHistoryMethod = getSubscribeHistoryMethod =
              io.grpc.MethodDescriptor.<com.jd.ai.grpc.proto.HistoryRequest, com.jd.ai.grpc.proto.ChatMessage>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SubscribeHistory"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.jd.ai.grpc.proto.HistoryRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.jd.ai.grpc.proto.ChatMessage.getDefaultInstance()))
              .setSchemaDescriptor(new ChatServiceMethodDescriptorSupplier("SubscribeHistory"))
              .build();
        }
      }
    }
    return getSubscribeHistoryMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.jd.ai.grpc.proto.ChatMessage,
      com.jd.ai.grpc.proto.BulkSendSummary> getBulkSendMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "BulkSend",
      requestType = com.jd.ai.grpc.proto.ChatMessage.class,
      responseType = com.jd.ai.grpc.proto.BulkSendSummary.class,
      methodType = io.grpc.MethodDescriptor.MethodType.CLIENT_STREAMING)
  public static io.grpc.MethodDescriptor<com.jd.ai.grpc.proto.ChatMessage,
      com.jd.ai.grpc.proto.BulkSendSummary> getBulkSendMethod() {
    io.grpc.MethodDescriptor<com.jd.ai.grpc.proto.ChatMessage, com.jd.ai.grpc.proto.BulkSendSummary> getBulkSendMethod;
    if ((getBulkSendMethod = ChatServiceGrpc.getBulkSendMethod) == null) {
      synchronized (ChatServiceGrpc.class) {
        if ((getBulkSendMethod = ChatServiceGrpc.getBulkSendMethod) == null) {
          ChatServiceGrpc.getBulkSendMethod = getBulkSendMethod =
              io.grpc.MethodDescriptor.<com.jd.ai.grpc.proto.ChatMessage, com.jd.ai.grpc.proto.BulkSendSummary>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.CLIENT_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "BulkSend"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.jd.ai.grpc.proto.ChatMessage.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.jd.ai.grpc.proto.BulkSendSummary.getDefaultInstance()))
              .setSchemaDescriptor(new ChatServiceMethodDescriptorSupplier("BulkSend"))
              .build();
        }
      }
    }
    return getBulkSendMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.jd.ai.grpc.proto.ChatMessage,
      com.jd.ai.grpc.proto.ChatMessage> getChatMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Chat",
      requestType = com.jd.ai.grpc.proto.ChatMessage.class,
      responseType = com.jd.ai.grpc.proto.ChatMessage.class,
      methodType = io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
  public static io.grpc.MethodDescriptor<com.jd.ai.grpc.proto.ChatMessage,
      com.jd.ai.grpc.proto.ChatMessage> getChatMethod() {
    io.grpc.MethodDescriptor<com.jd.ai.grpc.proto.ChatMessage, com.jd.ai.grpc.proto.ChatMessage> getChatMethod;
    if ((getChatMethod = ChatServiceGrpc.getChatMethod) == null) {
      synchronized (ChatServiceGrpc.class) {
        if ((getChatMethod = ChatServiceGrpc.getChatMethod) == null) {
          ChatServiceGrpc.getChatMethod = getChatMethod =
              io.grpc.MethodDescriptor.<com.jd.ai.grpc.proto.ChatMessage, com.jd.ai.grpc.proto.ChatMessage>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Chat"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.jd.ai.grpc.proto.ChatMessage.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.jd.ai.grpc.proto.ChatMessage.getDefaultInstance()))
              .setSchemaDescriptor(new ChatServiceMethodDescriptorSupplier("Chat"))
              .build();
        }
      }
    }
    return getChatMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ChatServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ChatServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ChatServiceStub>() {
        @java.lang.Override
        public ChatServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ChatServiceStub(channel, callOptions);
        }
      };
    return ChatServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ChatServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ChatServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ChatServiceBlockingStub>() {
        @java.lang.Override
        public ChatServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ChatServiceBlockingStub(channel, callOptions);
        }
      };
    return ChatServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ChatServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ChatServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ChatServiceFutureStub>() {
        @java.lang.Override
        public ChatServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ChatServiceFutureStub(channel, callOptions);
        }
      };
    return ChatServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * 聊天服务：一次覆盖 gRPC 的四种调用模式，方便学习对比
   * </pre>
   */
  public interface AsyncService {

    /**
     * <pre>
     * 1) 一元调用 (Unary)：客户端发一个请求，服务端返回一个响应
     *    最像普通函数调用，最容易上手
     * </pre>
     */
    default void login(com.jd.ai.grpc.proto.LoginRequest request,
        io.grpc.stub.StreamObserver<com.jd.ai.grpc.proto.LoginResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getLoginMethod(), responseObserver);
    }

    /**
     * <pre>
     * 2) 服务端流 (Server Streaming)：客户端发一个请求，服务端持续返回多个消息
     *    典型场景：订阅历史消息、推送通知
     * </pre>
     */
    default void subscribeHistory(com.jd.ai.grpc.proto.HistoryRequest request,
        io.grpc.stub.StreamObserver<com.jd.ai.grpc.proto.ChatMessage> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSubscribeHistoryMethod(), responseObserver);
    }

    /**
     * <pre>
     * 3) 客户端流 (Client Streaming)：客户端持续发送多个消息，服务端最后返回一个汇总
     *    典型场景：上传日志、批量打点
     * </pre>
     */
    default io.grpc.stub.StreamObserver<com.jd.ai.grpc.proto.ChatMessage> bulkSend(
        io.grpc.stub.StreamObserver<com.jd.ai.grpc.proto.BulkSendSummary> responseObserver) {
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getBulkSendMethod(), responseObserver);
    }

    /**
     * <pre>
     * 4) 双向流 (Bidirectional Streaming)：双方独立地持续收发消息
     *    典型场景：聊天室、实时协同
     * </pre>
     */
    default io.grpc.stub.StreamObserver<com.jd.ai.grpc.proto.ChatMessage> chat(
        io.grpc.stub.StreamObserver<com.jd.ai.grpc.proto.ChatMessage> responseObserver) {
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getChatMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service ChatService.
   * <pre>
   * 聊天服务：一次覆盖 gRPC 的四种调用模式，方便学习对比
   * </pre>
   */
  public static abstract class ChatServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return ChatServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service ChatService.
   * <pre>
   * 聊天服务：一次覆盖 gRPC 的四种调用模式，方便学习对比
   * </pre>
   */
  public static final class ChatServiceStub
      extends io.grpc.stub.AbstractAsyncStub<ChatServiceStub> {
    private ChatServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ChatServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ChatServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 1) 一元调用 (Unary)：客户端发一个请求，服务端返回一个响应
     *    最像普通函数调用，最容易上手
     * </pre>
     */
    public void login(com.jd.ai.grpc.proto.LoginRequest request,
        io.grpc.stub.StreamObserver<com.jd.ai.grpc.proto.LoginResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getLoginMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 2) 服务端流 (Server Streaming)：客户端发一个请求，服务端持续返回多个消息
     *    典型场景：订阅历史消息、推送通知
     * </pre>
     */
    public void subscribeHistory(com.jd.ai.grpc.proto.HistoryRequest request,
        io.grpc.stub.StreamObserver<com.jd.ai.grpc.proto.ChatMessage> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getSubscribeHistoryMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 3) 客户端流 (Client Streaming)：客户端持续发送多个消息，服务端最后返回一个汇总
     *    典型场景：上传日志、批量打点
     * </pre>
     */
    public io.grpc.stub.StreamObserver<com.jd.ai.grpc.proto.ChatMessage> bulkSend(
        io.grpc.stub.StreamObserver<com.jd.ai.grpc.proto.BulkSendSummary> responseObserver) {
      return io.grpc.stub.ClientCalls.asyncClientStreamingCall(
          getChannel().newCall(getBulkSendMethod(), getCallOptions()), responseObserver);
    }

    /**
     * <pre>
     * 4) 双向流 (Bidirectional Streaming)：双方独立地持续收发消息
     *    典型场景：聊天室、实时协同
     * </pre>
     */
    public io.grpc.stub.StreamObserver<com.jd.ai.grpc.proto.ChatMessage> chat(
        io.grpc.stub.StreamObserver<com.jd.ai.grpc.proto.ChatMessage> responseObserver) {
      return io.grpc.stub.ClientCalls.asyncBidiStreamingCall(
          getChannel().newCall(getChatMethod(), getCallOptions()), responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service ChatService.
   * <pre>
   * 聊天服务：一次覆盖 gRPC 的四种调用模式，方便学习对比
   * </pre>
   */
  public static final class ChatServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<ChatServiceBlockingStub> {
    private ChatServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ChatServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ChatServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 1) 一元调用 (Unary)：客户端发一个请求，服务端返回一个响应
     *    最像普通函数调用，最容易上手
     * </pre>
     */
    public com.jd.ai.grpc.proto.LoginResponse login(com.jd.ai.grpc.proto.LoginRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getLoginMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 2) 服务端流 (Server Streaming)：客户端发一个请求，服务端持续返回多个消息
     *    典型场景：订阅历史消息、推送通知
     * </pre>
     */
    public java.util.Iterator<com.jd.ai.grpc.proto.ChatMessage> subscribeHistory(
        com.jd.ai.grpc.proto.HistoryRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getSubscribeHistoryMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service ChatService.
   * <pre>
   * 聊天服务：一次覆盖 gRPC 的四种调用模式，方便学习对比
   * </pre>
   */
  public static final class ChatServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<ChatServiceFutureStub> {
    private ChatServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ChatServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ChatServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 1) 一元调用 (Unary)：客户端发一个请求，服务端返回一个响应
     *    最像普通函数调用，最容易上手
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.jd.ai.grpc.proto.LoginResponse> login(
        com.jd.ai.grpc.proto.LoginRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getLoginMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LOGIN = 0;
  private static final int METHODID_SUBSCRIBE_HISTORY = 1;
  private static final int METHODID_BULK_SEND = 2;
  private static final int METHODID_CHAT = 3;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final AsyncService serviceImpl;
    private final int methodId;

    MethodHandlers(AsyncService serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LOGIN:
          serviceImpl.login((com.jd.ai.grpc.proto.LoginRequest) request,
              (io.grpc.stub.StreamObserver<com.jd.ai.grpc.proto.LoginResponse>) responseObserver);
          break;
        case METHODID_SUBSCRIBE_HISTORY:
          serviceImpl.subscribeHistory((com.jd.ai.grpc.proto.HistoryRequest) request,
              (io.grpc.stub.StreamObserver<com.jd.ai.grpc.proto.ChatMessage>) responseObserver);
          break;
        default:
          throw new AssertionError();
      }
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public io.grpc.stub.StreamObserver<Req> invoke(
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_BULK_SEND:
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.bulkSend(
              (io.grpc.stub.StreamObserver<com.jd.ai.grpc.proto.BulkSendSummary>) responseObserver);
        case METHODID_CHAT:
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.chat(
              (io.grpc.stub.StreamObserver<com.jd.ai.grpc.proto.ChatMessage>) responseObserver);
        default:
          throw new AssertionError();
      }
    }
  }

  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
        .addMethod(
          getLoginMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.jd.ai.grpc.proto.LoginRequest,
              com.jd.ai.grpc.proto.LoginResponse>(
                service, METHODID_LOGIN)))
        .addMethod(
          getSubscribeHistoryMethod(),
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
            new MethodHandlers<
              com.jd.ai.grpc.proto.HistoryRequest,
              com.jd.ai.grpc.proto.ChatMessage>(
                service, METHODID_SUBSCRIBE_HISTORY)))
        .addMethod(
          getBulkSendMethod(),
          io.grpc.stub.ServerCalls.asyncClientStreamingCall(
            new MethodHandlers<
              com.jd.ai.grpc.proto.ChatMessage,
              com.jd.ai.grpc.proto.BulkSendSummary>(
                service, METHODID_BULK_SEND)))
        .addMethod(
          getChatMethod(),
          io.grpc.stub.ServerCalls.asyncBidiStreamingCall(
            new MethodHandlers<
              com.jd.ai.grpc.proto.ChatMessage,
              com.jd.ai.grpc.proto.ChatMessage>(
                service, METHODID_CHAT)))
        .build();
  }

  private static abstract class ChatServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ChatServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.jd.ai.grpc.proto.ChatProto.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ChatService");
    }
  }

  private static final class ChatServiceFileDescriptorSupplier
      extends ChatServiceBaseDescriptorSupplier {
    ChatServiceFileDescriptorSupplier() {}
  }

  private static final class ChatServiceMethodDescriptorSupplier
      extends ChatServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    ChatServiceMethodDescriptorSupplier(java.lang.String methodName) {
      this.methodName = methodName;
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
      return getServiceDescriptor().findMethodByName(methodName);
    }
  }

  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    if (result == null) {
      synchronized (ChatServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ChatServiceFileDescriptorSupplier())
              .addMethod(getLoginMethod())
              .addMethod(getSubscribeHistoryMethod())
              .addMethod(getBulkSendMethod())
              .addMethod(getChatMethod())
              .build();
        }
      }
    }
    return result;
  }
}
