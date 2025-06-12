package io.github.venkat1701.rearclang.grpc.progress;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.64.0)",
    comments = "Source: progress/progress.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class ProgressServiceGrpc {

  private ProgressServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "rearclang.ProgressService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.progress.MarkSubtopicCompletedRequest,
      com.google.protobuf.Empty> getMarkSubtopicCompletedMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "MarkSubtopicCompleted",
      requestType = io.github.venkat1701.rearclang.grpc.progress.MarkSubtopicCompletedRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.progress.MarkSubtopicCompletedRequest,
      com.google.protobuf.Empty> getMarkSubtopicCompletedMethod() {
    io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.progress.MarkSubtopicCompletedRequest, com.google.protobuf.Empty> getMarkSubtopicCompletedMethod;
    if ((getMarkSubtopicCompletedMethod = ProgressServiceGrpc.getMarkSubtopicCompletedMethod) == null) {
      synchronized (ProgressServiceGrpc.class) {
        if ((getMarkSubtopicCompletedMethod = ProgressServiceGrpc.getMarkSubtopicCompletedMethod) == null) {
          ProgressServiceGrpc.getMarkSubtopicCompletedMethod = getMarkSubtopicCompletedMethod =
              io.grpc.MethodDescriptor.<io.github.venkat1701.rearclang.grpc.progress.MarkSubtopicCompletedRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "MarkSubtopicCompleted"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  io.github.venkat1701.rearclang.grpc.progress.MarkSubtopicCompletedRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ProgressServiceMethodDescriptorSupplier("MarkSubtopicCompleted"))
              .build();
        }
      }
    }
    return getMarkSubtopicCompletedMethod;
  }

  private static volatile io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.progress.UpdateTimeSpentRequest,
      com.google.protobuf.Empty> getUpdateTimeSpentMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateTimeSpent",
      requestType = io.github.venkat1701.rearclang.grpc.progress.UpdateTimeSpentRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.progress.UpdateTimeSpentRequest,
      com.google.protobuf.Empty> getUpdateTimeSpentMethod() {
    io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.progress.UpdateTimeSpentRequest, com.google.protobuf.Empty> getUpdateTimeSpentMethod;
    if ((getUpdateTimeSpentMethod = ProgressServiceGrpc.getUpdateTimeSpentMethod) == null) {
      synchronized (ProgressServiceGrpc.class) {
        if ((getUpdateTimeSpentMethod = ProgressServiceGrpc.getUpdateTimeSpentMethod) == null) {
          ProgressServiceGrpc.getUpdateTimeSpentMethod = getUpdateTimeSpentMethod =
              io.grpc.MethodDescriptor.<io.github.venkat1701.rearclang.grpc.progress.UpdateTimeSpentRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateTimeSpent"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  io.github.venkat1701.rearclang.grpc.progress.UpdateTimeSpentRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ProgressServiceMethodDescriptorSupplier("UpdateTimeSpent"))
              .build();
        }
      }
    }
    return getUpdateTimeSpentMethod;
  }

  private static volatile io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.progress.GetCompletedSubtopicsRequest,
      io.github.venkat1701.rearclang.grpc.progress.GetCompletedSubtopicsResponse> getGetCompletedSubtopicsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetCompletedSubtopics",
      requestType = io.github.venkat1701.rearclang.grpc.progress.GetCompletedSubtopicsRequest.class,
      responseType = io.github.venkat1701.rearclang.grpc.progress.GetCompletedSubtopicsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.progress.GetCompletedSubtopicsRequest,
      io.github.venkat1701.rearclang.grpc.progress.GetCompletedSubtopicsResponse> getGetCompletedSubtopicsMethod() {
    io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.progress.GetCompletedSubtopicsRequest, io.github.venkat1701.rearclang.grpc.progress.GetCompletedSubtopicsResponse> getGetCompletedSubtopicsMethod;
    if ((getGetCompletedSubtopicsMethod = ProgressServiceGrpc.getGetCompletedSubtopicsMethod) == null) {
      synchronized (ProgressServiceGrpc.class) {
        if ((getGetCompletedSubtopicsMethod = ProgressServiceGrpc.getGetCompletedSubtopicsMethod) == null) {
          ProgressServiceGrpc.getGetCompletedSubtopicsMethod = getGetCompletedSubtopicsMethod =
              io.grpc.MethodDescriptor.<io.github.venkat1701.rearclang.grpc.progress.GetCompletedSubtopicsRequest, io.github.venkat1701.rearclang.grpc.progress.GetCompletedSubtopicsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetCompletedSubtopics"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  io.github.venkat1701.rearclang.grpc.progress.GetCompletedSubtopicsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  io.github.venkat1701.rearclang.grpc.progress.GetCompletedSubtopicsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ProgressServiceMethodDescriptorSupplier("GetCompletedSubtopics"))
              .build();
        }
      }
    }
    return getGetCompletedSubtopicsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.progress.GetCourseProgressRequest,
      io.github.venkat1701.rearclang.grpc.progress.CourseProgress> getGetCourseProgressMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetCourseProgress",
      requestType = io.github.venkat1701.rearclang.grpc.progress.GetCourseProgressRequest.class,
      responseType = io.github.venkat1701.rearclang.grpc.progress.CourseProgress.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.progress.GetCourseProgressRequest,
      io.github.venkat1701.rearclang.grpc.progress.CourseProgress> getGetCourseProgressMethod() {
    io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.progress.GetCourseProgressRequest, io.github.venkat1701.rearclang.grpc.progress.CourseProgress> getGetCourseProgressMethod;
    if ((getGetCourseProgressMethod = ProgressServiceGrpc.getGetCourseProgressMethod) == null) {
      synchronized (ProgressServiceGrpc.class) {
        if ((getGetCourseProgressMethod = ProgressServiceGrpc.getGetCourseProgressMethod) == null) {
          ProgressServiceGrpc.getGetCourseProgressMethod = getGetCourseProgressMethod =
              io.grpc.MethodDescriptor.<io.github.venkat1701.rearclang.grpc.progress.GetCourseProgressRequest, io.github.venkat1701.rearclang.grpc.progress.CourseProgress>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetCourseProgress"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  io.github.venkat1701.rearclang.grpc.progress.GetCourseProgressRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  io.github.venkat1701.rearclang.grpc.progress.CourseProgress.getDefaultInstance()))
              .setSchemaDescriptor(new ProgressServiceMethodDescriptorSupplier("GetCourseProgress"))
              .build();
        }
      }
    }
    return getGetCourseProgressMethod;
  }

  private static volatile io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.progress.CalculateCompletionRequest,
      io.github.venkat1701.rearclang.grpc.progress.CompletionPercentageResponse> getCalculateCompletionPercentageMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CalculateCompletionPercentage",
      requestType = io.github.venkat1701.rearclang.grpc.progress.CalculateCompletionRequest.class,
      responseType = io.github.venkat1701.rearclang.grpc.progress.CompletionPercentageResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.progress.CalculateCompletionRequest,
      io.github.venkat1701.rearclang.grpc.progress.CompletionPercentageResponse> getCalculateCompletionPercentageMethod() {
    io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.progress.CalculateCompletionRequest, io.github.venkat1701.rearclang.grpc.progress.CompletionPercentageResponse> getCalculateCompletionPercentageMethod;
    if ((getCalculateCompletionPercentageMethod = ProgressServiceGrpc.getCalculateCompletionPercentageMethod) == null) {
      synchronized (ProgressServiceGrpc.class) {
        if ((getCalculateCompletionPercentageMethod = ProgressServiceGrpc.getCalculateCompletionPercentageMethod) == null) {
          ProgressServiceGrpc.getCalculateCompletionPercentageMethod = getCalculateCompletionPercentageMethod =
              io.grpc.MethodDescriptor.<io.github.venkat1701.rearclang.grpc.progress.CalculateCompletionRequest, io.github.venkat1701.rearclang.grpc.progress.CompletionPercentageResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CalculateCompletionPercentage"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  io.github.venkat1701.rearclang.grpc.progress.CalculateCompletionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  io.github.venkat1701.rearclang.grpc.progress.CompletionPercentageResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ProgressServiceMethodDescriptorSupplier("CalculateCompletionPercentage"))
              .build();
        }
      }
    }
    return getCalculateCompletionPercentageMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ProgressServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ProgressServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ProgressServiceStub>() {
        @java.lang.Override
        public ProgressServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ProgressServiceStub(channel, callOptions);
        }
      };
    return ProgressServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ProgressServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ProgressServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ProgressServiceBlockingStub>() {
        @java.lang.Override
        public ProgressServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ProgressServiceBlockingStub(channel, callOptions);
        }
      };
    return ProgressServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ProgressServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ProgressServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ProgressServiceFutureStub>() {
        @java.lang.Override
        public ProgressServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ProgressServiceFutureStub(channel, callOptions);
        }
      };
    return ProgressServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void markSubtopicCompleted(io.github.venkat1701.rearclang.grpc.progress.MarkSubtopicCompletedRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getMarkSubtopicCompletedMethod(), responseObserver);
    }

    /**
     */
    default void updateTimeSpent(io.github.venkat1701.rearclang.grpc.progress.UpdateTimeSpentRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateTimeSpentMethod(), responseObserver);
    }

    /**
     */
    default void getCompletedSubtopics(io.github.venkat1701.rearclang.grpc.progress.GetCompletedSubtopicsRequest request,
        io.grpc.stub.StreamObserver<io.github.venkat1701.rearclang.grpc.progress.GetCompletedSubtopicsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetCompletedSubtopicsMethod(), responseObserver);
    }

    /**
     */
    default void getCourseProgress(io.github.venkat1701.rearclang.grpc.progress.GetCourseProgressRequest request,
        io.grpc.stub.StreamObserver<io.github.venkat1701.rearclang.grpc.progress.CourseProgress> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetCourseProgressMethod(), responseObserver);
    }

    /**
     */
    default void calculateCompletionPercentage(io.github.venkat1701.rearclang.grpc.progress.CalculateCompletionRequest request,
        io.grpc.stub.StreamObserver<io.github.venkat1701.rearclang.grpc.progress.CompletionPercentageResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCalculateCompletionPercentageMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service ProgressService.
   */
  public static abstract class ProgressServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return ProgressServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service ProgressService.
   */
  public static final class ProgressServiceStub
      extends io.grpc.stub.AbstractAsyncStub<ProgressServiceStub> {
    private ProgressServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ProgressServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ProgressServiceStub(channel, callOptions);
    }

    /**
     */
    public void markSubtopicCompleted(io.github.venkat1701.rearclang.grpc.progress.MarkSubtopicCompletedRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getMarkSubtopicCompletedMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void updateTimeSpent(io.github.venkat1701.rearclang.grpc.progress.UpdateTimeSpentRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateTimeSpentMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getCompletedSubtopics(io.github.venkat1701.rearclang.grpc.progress.GetCompletedSubtopicsRequest request,
        io.grpc.stub.StreamObserver<io.github.venkat1701.rearclang.grpc.progress.GetCompletedSubtopicsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetCompletedSubtopicsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getCourseProgress(io.github.venkat1701.rearclang.grpc.progress.GetCourseProgressRequest request,
        io.grpc.stub.StreamObserver<io.github.venkat1701.rearclang.grpc.progress.CourseProgress> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetCourseProgressMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void calculateCompletionPercentage(io.github.venkat1701.rearclang.grpc.progress.CalculateCompletionRequest request,
        io.grpc.stub.StreamObserver<io.github.venkat1701.rearclang.grpc.progress.CompletionPercentageResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCalculateCompletionPercentageMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service ProgressService.
   */
  public static final class ProgressServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<ProgressServiceBlockingStub> {
    private ProgressServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ProgressServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ProgressServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.google.protobuf.Empty markSubtopicCompleted(io.github.venkat1701.rearclang.grpc.progress.MarkSubtopicCompletedRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getMarkSubtopicCompletedMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.google.protobuf.Empty updateTimeSpent(io.github.venkat1701.rearclang.grpc.progress.UpdateTimeSpentRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateTimeSpentMethod(), getCallOptions(), request);
    }

    /**
     */
    public io.github.venkat1701.rearclang.grpc.progress.GetCompletedSubtopicsResponse getCompletedSubtopics(io.github.venkat1701.rearclang.grpc.progress.GetCompletedSubtopicsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetCompletedSubtopicsMethod(), getCallOptions(), request);
    }

    /**
     */
    public io.github.venkat1701.rearclang.grpc.progress.CourseProgress getCourseProgress(io.github.venkat1701.rearclang.grpc.progress.GetCourseProgressRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetCourseProgressMethod(), getCallOptions(), request);
    }

    /**
     */
    public io.github.venkat1701.rearclang.grpc.progress.CompletionPercentageResponse calculateCompletionPercentage(io.github.venkat1701.rearclang.grpc.progress.CalculateCompletionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCalculateCompletionPercentageMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service ProgressService.
   */
  public static final class ProgressServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<ProgressServiceFutureStub> {
    private ProgressServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ProgressServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ProgressServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> markSubtopicCompleted(
        io.github.venkat1701.rearclang.grpc.progress.MarkSubtopicCompletedRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getMarkSubtopicCompletedMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> updateTimeSpent(
        io.github.venkat1701.rearclang.grpc.progress.UpdateTimeSpentRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateTimeSpentMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<io.github.venkat1701.rearclang.grpc.progress.GetCompletedSubtopicsResponse> getCompletedSubtopics(
        io.github.venkat1701.rearclang.grpc.progress.GetCompletedSubtopicsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetCompletedSubtopicsMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<io.github.venkat1701.rearclang.grpc.progress.CourseProgress> getCourseProgress(
        io.github.venkat1701.rearclang.grpc.progress.GetCourseProgressRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetCourseProgressMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<io.github.venkat1701.rearclang.grpc.progress.CompletionPercentageResponse> calculateCompletionPercentage(
        io.github.venkat1701.rearclang.grpc.progress.CalculateCompletionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCalculateCompletionPercentageMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_MARK_SUBTOPIC_COMPLETED = 0;
  private static final int METHODID_UPDATE_TIME_SPENT = 1;
  private static final int METHODID_GET_COMPLETED_SUBTOPICS = 2;
  private static final int METHODID_GET_COURSE_PROGRESS = 3;
  private static final int METHODID_CALCULATE_COMPLETION_PERCENTAGE = 4;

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
        case METHODID_MARK_SUBTOPIC_COMPLETED:
          serviceImpl.markSubtopicCompleted((io.github.venkat1701.rearclang.grpc.progress.MarkSubtopicCompletedRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_UPDATE_TIME_SPENT:
          serviceImpl.updateTimeSpent((io.github.venkat1701.rearclang.grpc.progress.UpdateTimeSpentRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_GET_COMPLETED_SUBTOPICS:
          serviceImpl.getCompletedSubtopics((io.github.venkat1701.rearclang.grpc.progress.GetCompletedSubtopicsRequest) request,
              (io.grpc.stub.StreamObserver<io.github.venkat1701.rearclang.grpc.progress.GetCompletedSubtopicsResponse>) responseObserver);
          break;
        case METHODID_GET_COURSE_PROGRESS:
          serviceImpl.getCourseProgress((io.github.venkat1701.rearclang.grpc.progress.GetCourseProgressRequest) request,
              (io.grpc.stub.StreamObserver<io.github.venkat1701.rearclang.grpc.progress.CourseProgress>) responseObserver);
          break;
        case METHODID_CALCULATE_COMPLETION_PERCENTAGE:
          serviceImpl.calculateCompletionPercentage((io.github.venkat1701.rearclang.grpc.progress.CalculateCompletionRequest) request,
              (io.grpc.stub.StreamObserver<io.github.venkat1701.rearclang.grpc.progress.CompletionPercentageResponse>) responseObserver);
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
          getMarkSubtopicCompletedMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              io.github.venkat1701.rearclang.grpc.progress.MarkSubtopicCompletedRequest,
              com.google.protobuf.Empty>(
                service, METHODID_MARK_SUBTOPIC_COMPLETED)))
        .addMethod(
          getUpdateTimeSpentMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              io.github.venkat1701.rearclang.grpc.progress.UpdateTimeSpentRequest,
              com.google.protobuf.Empty>(
                service, METHODID_UPDATE_TIME_SPENT)))
        .addMethod(
          getGetCompletedSubtopicsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              io.github.venkat1701.rearclang.grpc.progress.GetCompletedSubtopicsRequest,
              io.github.venkat1701.rearclang.grpc.progress.GetCompletedSubtopicsResponse>(
                service, METHODID_GET_COMPLETED_SUBTOPICS)))
        .addMethod(
          getGetCourseProgressMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              io.github.venkat1701.rearclang.grpc.progress.GetCourseProgressRequest,
              io.github.venkat1701.rearclang.grpc.progress.CourseProgress>(
                service, METHODID_GET_COURSE_PROGRESS)))
        .addMethod(
          getCalculateCompletionPercentageMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              io.github.venkat1701.rearclang.grpc.progress.CalculateCompletionRequest,
              io.github.venkat1701.rearclang.grpc.progress.CompletionPercentageResponse>(
                service, METHODID_CALCULATE_COMPLETION_PERCENTAGE)))
        .build();
  }

  private static abstract class ProgressServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ProgressServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return io.github.venkat1701.rearclang.grpc.progress.Progress.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ProgressService");
    }
  }

  private static final class ProgressServiceFileDescriptorSupplier
      extends ProgressServiceBaseDescriptorSupplier {
    ProgressServiceFileDescriptorSupplier() {}
  }

  private static final class ProgressServiceMethodDescriptorSupplier
      extends ProgressServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    ProgressServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (ProgressServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ProgressServiceFileDescriptorSupplier())
              .addMethod(getMarkSubtopicCompletedMethod())
              .addMethod(getUpdateTimeSpentMethod())
              .addMethod(getGetCompletedSubtopicsMethod())
              .addMethod(getGetCourseProgressMethod())
              .addMethod(getCalculateCompletionPercentageMethod())
              .build();
        }
      }
    }
    return result;
  }
}
