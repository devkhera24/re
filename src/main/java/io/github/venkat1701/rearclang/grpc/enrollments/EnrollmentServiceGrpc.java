package io.github.venkat1701.rearclang.grpc.enrollments;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.64.0)",
    comments = "Source: enrollment/enrollment.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class EnrollmentServiceGrpc {

  private EnrollmentServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "rearclang.EnrollmentService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.enrollments.EnrollmentRequest,
      io.github.venkat1701.rearclang.grpc.enrollments.EnrolledCourse> getEnrollIntoCourseMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "EnrollIntoCourse",
      requestType = io.github.venkat1701.rearclang.grpc.enrollments.EnrollmentRequest.class,
      responseType = io.github.venkat1701.rearclang.grpc.enrollments.EnrolledCourse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.enrollments.EnrollmentRequest,
      io.github.venkat1701.rearclang.grpc.enrollments.EnrolledCourse> getEnrollIntoCourseMethod() {
    io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.enrollments.EnrollmentRequest, io.github.venkat1701.rearclang.grpc.enrollments.EnrolledCourse> getEnrollIntoCourseMethod;
    if ((getEnrollIntoCourseMethod = EnrollmentServiceGrpc.getEnrollIntoCourseMethod) == null) {
      synchronized (EnrollmentServiceGrpc.class) {
        if ((getEnrollIntoCourseMethod = EnrollmentServiceGrpc.getEnrollIntoCourseMethod) == null) {
          EnrollmentServiceGrpc.getEnrollIntoCourseMethod = getEnrollIntoCourseMethod =
              io.grpc.MethodDescriptor.<io.github.venkat1701.rearclang.grpc.enrollments.EnrollmentRequest, io.github.venkat1701.rearclang.grpc.enrollments.EnrolledCourse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "EnrollIntoCourse"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  io.github.venkat1701.rearclang.grpc.enrollments.EnrollmentRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  io.github.venkat1701.rearclang.grpc.enrollments.EnrolledCourse.getDefaultInstance()))
              .setSchemaDescriptor(new EnrollmentServiceMethodDescriptorSupplier("EnrollIntoCourse"))
              .build();
        }
      }
    }
    return getEnrollIntoCourseMethod;
  }

  private static volatile io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.enrollments.GetUserEnrollmentsRequest,
      io.github.venkat1701.rearclang.grpc.enrollments.GetUserEnrollmentsResponse> getGetUserEnrollmentsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetUserEnrollments",
      requestType = io.github.venkat1701.rearclang.grpc.enrollments.GetUserEnrollmentsRequest.class,
      responseType = io.github.venkat1701.rearclang.grpc.enrollments.GetUserEnrollmentsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.enrollments.GetUserEnrollmentsRequest,
      io.github.venkat1701.rearclang.grpc.enrollments.GetUserEnrollmentsResponse> getGetUserEnrollmentsMethod() {
    io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.enrollments.GetUserEnrollmentsRequest, io.github.venkat1701.rearclang.grpc.enrollments.GetUserEnrollmentsResponse> getGetUserEnrollmentsMethod;
    if ((getGetUserEnrollmentsMethod = EnrollmentServiceGrpc.getGetUserEnrollmentsMethod) == null) {
      synchronized (EnrollmentServiceGrpc.class) {
        if ((getGetUserEnrollmentsMethod = EnrollmentServiceGrpc.getGetUserEnrollmentsMethod) == null) {
          EnrollmentServiceGrpc.getGetUserEnrollmentsMethod = getGetUserEnrollmentsMethod =
              io.grpc.MethodDescriptor.<io.github.venkat1701.rearclang.grpc.enrollments.GetUserEnrollmentsRequest, io.github.venkat1701.rearclang.grpc.enrollments.GetUserEnrollmentsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetUserEnrollments"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  io.github.venkat1701.rearclang.grpc.enrollments.GetUserEnrollmentsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  io.github.venkat1701.rearclang.grpc.enrollments.GetUserEnrollmentsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new EnrollmentServiceMethodDescriptorSupplier("GetUserEnrollments"))
              .build();
        }
      }
    }
    return getGetUserEnrollmentsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.enrollments.UnenrollmentRequest,
      com.google.protobuf.Empty> getUnenrollFromCourseMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UnenrollFromCourse",
      requestType = io.github.venkat1701.rearclang.grpc.enrollments.UnenrollmentRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.enrollments.UnenrollmentRequest,
      com.google.protobuf.Empty> getUnenrollFromCourseMethod() {
    io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.enrollments.UnenrollmentRequest, com.google.protobuf.Empty> getUnenrollFromCourseMethod;
    if ((getUnenrollFromCourseMethod = EnrollmentServiceGrpc.getUnenrollFromCourseMethod) == null) {
      synchronized (EnrollmentServiceGrpc.class) {
        if ((getUnenrollFromCourseMethod = EnrollmentServiceGrpc.getUnenrollFromCourseMethod) == null) {
          EnrollmentServiceGrpc.getUnenrollFromCourseMethod = getUnenrollFromCourseMethod =
              io.grpc.MethodDescriptor.<io.github.venkat1701.rearclang.grpc.enrollments.UnenrollmentRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UnenrollFromCourse"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  io.github.venkat1701.rearclang.grpc.enrollments.UnenrollmentRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new EnrollmentServiceMethodDescriptorSupplier("UnenrollFromCourse"))
              .build();
        }
      }
    }
    return getUnenrollFromCourseMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static EnrollmentServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<EnrollmentServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<EnrollmentServiceStub>() {
        @java.lang.Override
        public EnrollmentServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new EnrollmentServiceStub(channel, callOptions);
        }
      };
    return EnrollmentServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static EnrollmentServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<EnrollmentServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<EnrollmentServiceBlockingStub>() {
        @java.lang.Override
        public EnrollmentServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new EnrollmentServiceBlockingStub(channel, callOptions);
        }
      };
    return EnrollmentServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static EnrollmentServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<EnrollmentServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<EnrollmentServiceFutureStub>() {
        @java.lang.Override
        public EnrollmentServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new EnrollmentServiceFutureStub(channel, callOptions);
        }
      };
    return EnrollmentServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void enrollIntoCourse(io.github.venkat1701.rearclang.grpc.enrollments.EnrollmentRequest request,
        io.grpc.stub.StreamObserver<io.github.venkat1701.rearclang.grpc.enrollments.EnrolledCourse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getEnrollIntoCourseMethod(), responseObserver);
    }

    /**
     */
    default void getUserEnrollments(io.github.venkat1701.rearclang.grpc.enrollments.GetUserEnrollmentsRequest request,
        io.grpc.stub.StreamObserver<io.github.venkat1701.rearclang.grpc.enrollments.GetUserEnrollmentsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetUserEnrollmentsMethod(), responseObserver);
    }

    /**
     */
    default void unenrollFromCourse(io.github.venkat1701.rearclang.grpc.enrollments.UnenrollmentRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUnenrollFromCourseMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service EnrollmentService.
   */
  public static abstract class EnrollmentServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return EnrollmentServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service EnrollmentService.
   */
  public static final class EnrollmentServiceStub
      extends io.grpc.stub.AbstractAsyncStub<EnrollmentServiceStub> {
    private EnrollmentServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected EnrollmentServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new EnrollmentServiceStub(channel, callOptions);
    }

    /**
     */
    public void enrollIntoCourse(io.github.venkat1701.rearclang.grpc.enrollments.EnrollmentRequest request,
        io.grpc.stub.StreamObserver<io.github.venkat1701.rearclang.grpc.enrollments.EnrolledCourse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getEnrollIntoCourseMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getUserEnrollments(io.github.venkat1701.rearclang.grpc.enrollments.GetUserEnrollmentsRequest request,
        io.grpc.stub.StreamObserver<io.github.venkat1701.rearclang.grpc.enrollments.GetUserEnrollmentsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetUserEnrollmentsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void unenrollFromCourse(io.github.venkat1701.rearclang.grpc.enrollments.UnenrollmentRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUnenrollFromCourseMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service EnrollmentService.
   */
  public static final class EnrollmentServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<EnrollmentServiceBlockingStub> {
    private EnrollmentServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected EnrollmentServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new EnrollmentServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public io.github.venkat1701.rearclang.grpc.enrollments.EnrolledCourse enrollIntoCourse(io.github.venkat1701.rearclang.grpc.enrollments.EnrollmentRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getEnrollIntoCourseMethod(), getCallOptions(), request);
    }

    /**
     */
    public io.github.venkat1701.rearclang.grpc.enrollments.GetUserEnrollmentsResponse getUserEnrollments(io.github.venkat1701.rearclang.grpc.enrollments.GetUserEnrollmentsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetUserEnrollmentsMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.google.protobuf.Empty unenrollFromCourse(io.github.venkat1701.rearclang.grpc.enrollments.UnenrollmentRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUnenrollFromCourseMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service EnrollmentService.
   */
  public static final class EnrollmentServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<EnrollmentServiceFutureStub> {
    private EnrollmentServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected EnrollmentServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new EnrollmentServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<io.github.venkat1701.rearclang.grpc.enrollments.EnrolledCourse> enrollIntoCourse(
        io.github.venkat1701.rearclang.grpc.enrollments.EnrollmentRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getEnrollIntoCourseMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<io.github.venkat1701.rearclang.grpc.enrollments.GetUserEnrollmentsResponse> getUserEnrollments(
        io.github.venkat1701.rearclang.grpc.enrollments.GetUserEnrollmentsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetUserEnrollmentsMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> unenrollFromCourse(
        io.github.venkat1701.rearclang.grpc.enrollments.UnenrollmentRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUnenrollFromCourseMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_ENROLL_INTO_COURSE = 0;
  private static final int METHODID_GET_USER_ENROLLMENTS = 1;
  private static final int METHODID_UNENROLL_FROM_COURSE = 2;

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
        case METHODID_ENROLL_INTO_COURSE:
          serviceImpl.enrollIntoCourse((io.github.venkat1701.rearclang.grpc.enrollments.EnrollmentRequest) request,
              (io.grpc.stub.StreamObserver<io.github.venkat1701.rearclang.grpc.enrollments.EnrolledCourse>) responseObserver);
          break;
        case METHODID_GET_USER_ENROLLMENTS:
          serviceImpl.getUserEnrollments((io.github.venkat1701.rearclang.grpc.enrollments.GetUserEnrollmentsRequest) request,
              (io.grpc.stub.StreamObserver<io.github.venkat1701.rearclang.grpc.enrollments.GetUserEnrollmentsResponse>) responseObserver);
          break;
        case METHODID_UNENROLL_FROM_COURSE:
          serviceImpl.unenrollFromCourse((io.github.venkat1701.rearclang.grpc.enrollments.UnenrollmentRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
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
          getEnrollIntoCourseMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              io.github.venkat1701.rearclang.grpc.enrollments.EnrollmentRequest,
              io.github.venkat1701.rearclang.grpc.enrollments.EnrolledCourse>(
                service, METHODID_ENROLL_INTO_COURSE)))
        .addMethod(
          getGetUserEnrollmentsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              io.github.venkat1701.rearclang.grpc.enrollments.GetUserEnrollmentsRequest,
              io.github.venkat1701.rearclang.grpc.enrollments.GetUserEnrollmentsResponse>(
                service, METHODID_GET_USER_ENROLLMENTS)))
        .addMethod(
          getUnenrollFromCourseMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              io.github.venkat1701.rearclang.grpc.enrollments.UnenrollmentRequest,
              com.google.protobuf.Empty>(
                service, METHODID_UNENROLL_FROM_COURSE)))
        .build();
  }

  private static abstract class EnrollmentServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    EnrollmentServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return io.github.venkat1701.rearclang.grpc.enrollments.Enrollment.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("EnrollmentService");
    }
  }

  private static final class EnrollmentServiceFileDescriptorSupplier
      extends EnrollmentServiceBaseDescriptorSupplier {
    EnrollmentServiceFileDescriptorSupplier() {}
  }

  private static final class EnrollmentServiceMethodDescriptorSupplier
      extends EnrollmentServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    EnrollmentServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (EnrollmentServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new EnrollmentServiceFileDescriptorSupplier())
              .addMethod(getEnrollIntoCourseMethod())
              .addMethod(getGetUserEnrollmentsMethod())
              .addMethod(getUnenrollFromCourseMethod())
              .build();
        }
      }
    }
    return result;
  }
}
