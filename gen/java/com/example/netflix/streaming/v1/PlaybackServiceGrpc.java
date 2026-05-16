package com.example.netflix.streaming.v1;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.66.0)",
    comments = "Source: netflix_video_streaming.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class PlaybackServiceGrpc {

  private PlaybackServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "netflix.streaming.v1.PlaybackService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.example.netflix.streaming.v1.StartPlaybackRequest,
      com.example.netflix.streaming.v1.PlaybackSession> getStartPlaybackMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "StartPlayback",
      requestType = com.example.netflix.streaming.v1.StartPlaybackRequest.class,
      responseType = com.example.netflix.streaming.v1.PlaybackSession.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.example.netflix.streaming.v1.StartPlaybackRequest,
      com.example.netflix.streaming.v1.PlaybackSession> getStartPlaybackMethod() {
    io.grpc.MethodDescriptor<com.example.netflix.streaming.v1.StartPlaybackRequest, com.example.netflix.streaming.v1.PlaybackSession> getStartPlaybackMethod;
    if ((getStartPlaybackMethod = PlaybackServiceGrpc.getStartPlaybackMethod) == null) {
      synchronized (PlaybackServiceGrpc.class) {
        if ((getStartPlaybackMethod = PlaybackServiceGrpc.getStartPlaybackMethod) == null) {
          PlaybackServiceGrpc.getStartPlaybackMethod = getStartPlaybackMethod =
              io.grpc.MethodDescriptor.<com.example.netflix.streaming.v1.StartPlaybackRequest, com.example.netflix.streaming.v1.PlaybackSession>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "StartPlayback"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.example.netflix.streaming.v1.StartPlaybackRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.example.netflix.streaming.v1.PlaybackSession.getDefaultInstance()))
              .setSchemaDescriptor(new PlaybackServiceMethodDescriptorSupplier("StartPlayback"))
              .build();
        }
      }
    }
    return getStartPlaybackMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.example.netflix.streaming.v1.StreamSegmentRequest,
      com.example.netflix.streaming.v1.VideoChunk> getStreamSegmentMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "StreamSegment",
      requestType = com.example.netflix.streaming.v1.StreamSegmentRequest.class,
      responseType = com.example.netflix.streaming.v1.VideoChunk.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<com.example.netflix.streaming.v1.StreamSegmentRequest,
      com.example.netflix.streaming.v1.VideoChunk> getStreamSegmentMethod() {
    io.grpc.MethodDescriptor<com.example.netflix.streaming.v1.StreamSegmentRequest, com.example.netflix.streaming.v1.VideoChunk> getStreamSegmentMethod;
    if ((getStreamSegmentMethod = PlaybackServiceGrpc.getStreamSegmentMethod) == null) {
      synchronized (PlaybackServiceGrpc.class) {
        if ((getStreamSegmentMethod = PlaybackServiceGrpc.getStreamSegmentMethod) == null) {
          PlaybackServiceGrpc.getStreamSegmentMethod = getStreamSegmentMethod =
              io.grpc.MethodDescriptor.<com.example.netflix.streaming.v1.StreamSegmentRequest, com.example.netflix.streaming.v1.VideoChunk>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "StreamSegment"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.example.netflix.streaming.v1.StreamSegmentRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.example.netflix.streaming.v1.VideoChunk.getDefaultInstance()))
              .setSchemaDescriptor(new PlaybackServiceMethodDescriptorSupplier("StreamSegment"))
              .build();
        }
      }
    }
    return getStreamSegmentMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.example.netflix.streaming.v1.HeartbeatRequest,
      com.example.netflix.streaming.v1.HeartbeatResponse> getHeartbeatMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Heartbeat",
      requestType = com.example.netflix.streaming.v1.HeartbeatRequest.class,
      responseType = com.example.netflix.streaming.v1.HeartbeatResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.example.netflix.streaming.v1.HeartbeatRequest,
      com.example.netflix.streaming.v1.HeartbeatResponse> getHeartbeatMethod() {
    io.grpc.MethodDescriptor<com.example.netflix.streaming.v1.HeartbeatRequest, com.example.netflix.streaming.v1.HeartbeatResponse> getHeartbeatMethod;
    if ((getHeartbeatMethod = PlaybackServiceGrpc.getHeartbeatMethod) == null) {
      synchronized (PlaybackServiceGrpc.class) {
        if ((getHeartbeatMethod = PlaybackServiceGrpc.getHeartbeatMethod) == null) {
          PlaybackServiceGrpc.getHeartbeatMethod = getHeartbeatMethod =
              io.grpc.MethodDescriptor.<com.example.netflix.streaming.v1.HeartbeatRequest, com.example.netflix.streaming.v1.HeartbeatResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Heartbeat"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.example.netflix.streaming.v1.HeartbeatRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.example.netflix.streaming.v1.HeartbeatResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PlaybackServiceMethodDescriptorSupplier("Heartbeat"))
              .build();
        }
      }
    }
    return getHeartbeatMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static PlaybackServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<PlaybackServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<PlaybackServiceStub>() {
        @java.lang.Override
        public PlaybackServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new PlaybackServiceStub(channel, callOptions);
        }
      };
    return PlaybackServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static PlaybackServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<PlaybackServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<PlaybackServiceBlockingStub>() {
        @java.lang.Override
        public PlaybackServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new PlaybackServiceBlockingStub(channel, callOptions);
        }
      };
    return PlaybackServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static PlaybackServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<PlaybackServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<PlaybackServiceFutureStub>() {
        @java.lang.Override
        public PlaybackServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new PlaybackServiceFutureStub(channel, callOptions);
        }
      };
    return PlaybackServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void startPlayback(com.example.netflix.streaming.v1.StartPlaybackRequest request,
        io.grpc.stub.StreamObserver<com.example.netflix.streaming.v1.PlaybackSession> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getStartPlaybackMethod(), responseObserver);
    }

    /**
     */
    default void streamSegment(com.example.netflix.streaming.v1.StreamSegmentRequest request,
        io.grpc.stub.StreamObserver<com.example.netflix.streaming.v1.VideoChunk> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getStreamSegmentMethod(), responseObserver);
    }

    /**
     */
    default void heartbeat(com.example.netflix.streaming.v1.HeartbeatRequest request,
        io.grpc.stub.StreamObserver<com.example.netflix.streaming.v1.HeartbeatResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getHeartbeatMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service PlaybackService.
   */
  public static abstract class PlaybackServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return PlaybackServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service PlaybackService.
   */
  public static final class PlaybackServiceStub
      extends io.grpc.stub.AbstractAsyncStub<PlaybackServiceStub> {
    private PlaybackServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PlaybackServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new PlaybackServiceStub(channel, callOptions);
    }

    /**
     */
    public void startPlayback(com.example.netflix.streaming.v1.StartPlaybackRequest request,
        io.grpc.stub.StreamObserver<com.example.netflix.streaming.v1.PlaybackSession> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getStartPlaybackMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void streamSegment(com.example.netflix.streaming.v1.StreamSegmentRequest request,
        io.grpc.stub.StreamObserver<com.example.netflix.streaming.v1.VideoChunk> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getStreamSegmentMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void heartbeat(com.example.netflix.streaming.v1.HeartbeatRequest request,
        io.grpc.stub.StreamObserver<com.example.netflix.streaming.v1.HeartbeatResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getHeartbeatMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service PlaybackService.
   */
  public static final class PlaybackServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<PlaybackServiceBlockingStub> {
    private PlaybackServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PlaybackServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new PlaybackServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.example.netflix.streaming.v1.PlaybackSession startPlayback(com.example.netflix.streaming.v1.StartPlaybackRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getStartPlaybackMethod(), getCallOptions(), request);
    }

    /**
     */
    public java.util.Iterator<com.example.netflix.streaming.v1.VideoChunk> streamSegment(
        com.example.netflix.streaming.v1.StreamSegmentRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getStreamSegmentMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.example.netflix.streaming.v1.HeartbeatResponse heartbeat(com.example.netflix.streaming.v1.HeartbeatRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getHeartbeatMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service PlaybackService.
   */
  public static final class PlaybackServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<PlaybackServiceFutureStub> {
    private PlaybackServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PlaybackServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new PlaybackServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.example.netflix.streaming.v1.PlaybackSession> startPlayback(
        com.example.netflix.streaming.v1.StartPlaybackRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getStartPlaybackMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.example.netflix.streaming.v1.HeartbeatResponse> heartbeat(
        com.example.netflix.streaming.v1.HeartbeatRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getHeartbeatMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_START_PLAYBACK = 0;
  private static final int METHODID_STREAM_SEGMENT = 1;
  private static final int METHODID_HEARTBEAT = 2;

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
        case METHODID_START_PLAYBACK:
          serviceImpl.startPlayback((com.example.netflix.streaming.v1.StartPlaybackRequest) request,
              (io.grpc.stub.StreamObserver<com.example.netflix.streaming.v1.PlaybackSession>) responseObserver);
          break;
        case METHODID_STREAM_SEGMENT:
          serviceImpl.streamSegment((com.example.netflix.streaming.v1.StreamSegmentRequest) request,
              (io.grpc.stub.StreamObserver<com.example.netflix.streaming.v1.VideoChunk>) responseObserver);
          break;
        case METHODID_HEARTBEAT:
          serviceImpl.heartbeat((com.example.netflix.streaming.v1.HeartbeatRequest) request,
              (io.grpc.stub.StreamObserver<com.example.netflix.streaming.v1.HeartbeatResponse>) responseObserver);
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
        default:
          throw new AssertionError();
      }
    }
  }

  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
        .addMethod(
          getStartPlaybackMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.example.netflix.streaming.v1.StartPlaybackRequest,
              com.example.netflix.streaming.v1.PlaybackSession>(
                service, METHODID_START_PLAYBACK)))
        .addMethod(
          getStreamSegmentMethod(),
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
            new MethodHandlers<
              com.example.netflix.streaming.v1.StreamSegmentRequest,
              com.example.netflix.streaming.v1.VideoChunk>(
                service, METHODID_STREAM_SEGMENT)))
        .addMethod(
          getHeartbeatMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.example.netflix.streaming.v1.HeartbeatRequest,
              com.example.netflix.streaming.v1.HeartbeatResponse>(
                service, METHODID_HEARTBEAT)))
        .build();
  }

  private static abstract class PlaybackServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    PlaybackServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.example.netflix.streaming.v1.NetflixStreamingProto.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("PlaybackService");
    }
  }

  private static final class PlaybackServiceFileDescriptorSupplier
      extends PlaybackServiceBaseDescriptorSupplier {
    PlaybackServiceFileDescriptorSupplier() {}
  }

  private static final class PlaybackServiceMethodDescriptorSupplier
      extends PlaybackServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    PlaybackServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (PlaybackServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new PlaybackServiceFileDescriptorSupplier())
              .addMethod(getStartPlaybackMethod())
              .addMethod(getStreamSegmentMethod())
              .addMethod(getHeartbeatMethod())
              .build();
        }
      }
    }
    return result;
  }
}
