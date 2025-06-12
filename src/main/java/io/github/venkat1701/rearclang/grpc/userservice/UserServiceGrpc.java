package io.github.venkat1701.rearclang.grpc.userservice;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.64.0)",
    comments = "Source: users/userservice.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class UserServiceGrpc {

  private UserServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "rearclang.UserService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.userservice.UserRegistrationRequest,
      io.github.venkat1701.rearclang.grpc.userservice.User> getRegisterUserMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RegisterUser",
      requestType = io.github.venkat1701.rearclang.grpc.userservice.UserRegistrationRequest.class,
      responseType = io.github.venkat1701.rearclang.grpc.userservice.User.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.userservice.UserRegistrationRequest,
      io.github.venkat1701.rearclang.grpc.userservice.User> getRegisterUserMethod() {
    io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.userservice.UserRegistrationRequest, io.github.venkat1701.rearclang.grpc.userservice.User> getRegisterUserMethod;
    if ((getRegisterUserMethod = UserServiceGrpc.getRegisterUserMethod) == null) {
      synchronized (UserServiceGrpc.class) {
        if ((getRegisterUserMethod = UserServiceGrpc.getRegisterUserMethod) == null) {
          UserServiceGrpc.getRegisterUserMethod = getRegisterUserMethod =
              io.grpc.MethodDescriptor.<io.github.venkat1701.rearclang.grpc.userservice.UserRegistrationRequest, io.github.venkat1701.rearclang.grpc.userservice.User>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RegisterUser"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  io.github.venkat1701.rearclang.grpc.userservice.UserRegistrationRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  io.github.venkat1701.rearclang.grpc.userservice.User.getDefaultInstance()))
              .setSchemaDescriptor(new UserServiceMethodDescriptorSupplier("RegisterUser"))
              .build();
        }
      }
    }
    return getRegisterUserMethod;
  }

  private static volatile io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.userservice.GetUserRequest,
      io.github.venkat1701.rearclang.grpc.userservice.User> getGetUserMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetUser",
      requestType = io.github.venkat1701.rearclang.grpc.userservice.GetUserRequest.class,
      responseType = io.github.venkat1701.rearclang.grpc.userservice.User.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.userservice.GetUserRequest,
      io.github.venkat1701.rearclang.grpc.userservice.User> getGetUserMethod() {
    io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.userservice.GetUserRequest, io.github.venkat1701.rearclang.grpc.userservice.User> getGetUserMethod;
    if ((getGetUserMethod = UserServiceGrpc.getGetUserMethod) == null) {
      synchronized (UserServiceGrpc.class) {
        if ((getGetUserMethod = UserServiceGrpc.getGetUserMethod) == null) {
          UserServiceGrpc.getGetUserMethod = getGetUserMethod =
              io.grpc.MethodDescriptor.<io.github.venkat1701.rearclang.grpc.userservice.GetUserRequest, io.github.venkat1701.rearclang.grpc.userservice.User>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetUser"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  io.github.venkat1701.rearclang.grpc.userservice.GetUserRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  io.github.venkat1701.rearclang.grpc.userservice.User.getDefaultInstance()))
              .setSchemaDescriptor(new UserServiceMethodDescriptorSupplier("GetUser"))
              .build();
        }
      }
    }
    return getGetUserMethod;
  }

  private static volatile io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.userservice.UpdateUserRequest,
      io.github.venkat1701.rearclang.grpc.userservice.User> getUpdateUserMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateUser",
      requestType = io.github.venkat1701.rearclang.grpc.userservice.UpdateUserRequest.class,
      responseType = io.github.venkat1701.rearclang.grpc.userservice.User.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.userservice.UpdateUserRequest,
      io.github.venkat1701.rearclang.grpc.userservice.User> getUpdateUserMethod() {
    io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.userservice.UpdateUserRequest, io.github.venkat1701.rearclang.grpc.userservice.User> getUpdateUserMethod;
    if ((getUpdateUserMethod = UserServiceGrpc.getUpdateUserMethod) == null) {
      synchronized (UserServiceGrpc.class) {
        if ((getUpdateUserMethod = UserServiceGrpc.getUpdateUserMethod) == null) {
          UserServiceGrpc.getUpdateUserMethod = getUpdateUserMethod =
              io.grpc.MethodDescriptor.<io.github.venkat1701.rearclang.grpc.userservice.UpdateUserRequest, io.github.venkat1701.rearclang.grpc.userservice.User>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateUser"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  io.github.venkat1701.rearclang.grpc.userservice.UpdateUserRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  io.github.venkat1701.rearclang.grpc.userservice.User.getDefaultInstance()))
              .setSchemaDescriptor(new UserServiceMethodDescriptorSupplier("UpdateUser"))
              .build();
        }
      }
    }
    return getUpdateUserMethod;
  }

  private static volatile io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.userservice.DeleteUserRequest,
      io.github.venkat1701.rearclang.grpc.userservice.User> getDeleteUserMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteUser",
      requestType = io.github.venkat1701.rearclang.grpc.userservice.DeleteUserRequest.class,
      responseType = io.github.venkat1701.rearclang.grpc.userservice.User.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.userservice.DeleteUserRequest,
      io.github.venkat1701.rearclang.grpc.userservice.User> getDeleteUserMethod() {
    io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.userservice.DeleteUserRequest, io.github.venkat1701.rearclang.grpc.userservice.User> getDeleteUserMethod;
    if ((getDeleteUserMethod = UserServiceGrpc.getDeleteUserMethod) == null) {
      synchronized (UserServiceGrpc.class) {
        if ((getDeleteUserMethod = UserServiceGrpc.getDeleteUserMethod) == null) {
          UserServiceGrpc.getDeleteUserMethod = getDeleteUserMethod =
              io.grpc.MethodDescriptor.<io.github.venkat1701.rearclang.grpc.userservice.DeleteUserRequest, io.github.venkat1701.rearclang.grpc.userservice.User>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteUser"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  io.github.venkat1701.rearclang.grpc.userservice.DeleteUserRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  io.github.venkat1701.rearclang.grpc.userservice.User.getDefaultInstance()))
              .setSchemaDescriptor(new UserServiceMethodDescriptorSupplier("DeleteUser"))
              .build();
        }
      }
    }
    return getDeleteUserMethod;
  }

  private static volatile io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.userservice.UpdateLearningPreferencesRequest,
      com.google.protobuf.Empty> getUpdateLearningPreferencesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateLearningPreferences",
      requestType = io.github.venkat1701.rearclang.grpc.userservice.UpdateLearningPreferencesRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.userservice.UpdateLearningPreferencesRequest,
      com.google.protobuf.Empty> getUpdateLearningPreferencesMethod() {
    io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.userservice.UpdateLearningPreferencesRequest, com.google.protobuf.Empty> getUpdateLearningPreferencesMethod;
    if ((getUpdateLearningPreferencesMethod = UserServiceGrpc.getUpdateLearningPreferencesMethod) == null) {
      synchronized (UserServiceGrpc.class) {
        if ((getUpdateLearningPreferencesMethod = UserServiceGrpc.getUpdateLearningPreferencesMethod) == null) {
          UserServiceGrpc.getUpdateLearningPreferencesMethod = getUpdateLearningPreferencesMethod =
              io.grpc.MethodDescriptor.<io.github.venkat1701.rearclang.grpc.userservice.UpdateLearningPreferencesRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateLearningPreferences"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  io.github.venkat1701.rearclang.grpc.userservice.UpdateLearningPreferencesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new UserServiceMethodDescriptorSupplier("UpdateLearningPreferences"))
              .build();
        }
      }
    }
    return getUpdateLearningPreferencesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.userservice.GetUserDashboardRequest,
      io.github.venkat1701.rearclang.grpc.userservice.UserProgressDashboard> getGetUserDashbooardMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetUserDashbooard",
      requestType = io.github.venkat1701.rearclang.grpc.userservice.GetUserDashboardRequest.class,
      responseType = io.github.venkat1701.rearclang.grpc.userservice.UserProgressDashboard.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.userservice.GetUserDashboardRequest,
      io.github.venkat1701.rearclang.grpc.userservice.UserProgressDashboard> getGetUserDashbooardMethod() {
    io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.userservice.GetUserDashboardRequest, io.github.venkat1701.rearclang.grpc.userservice.UserProgressDashboard> getGetUserDashbooardMethod;
    if ((getGetUserDashbooardMethod = UserServiceGrpc.getGetUserDashbooardMethod) == null) {
      synchronized (UserServiceGrpc.class) {
        if ((getGetUserDashbooardMethod = UserServiceGrpc.getGetUserDashbooardMethod) == null) {
          UserServiceGrpc.getGetUserDashbooardMethod = getGetUserDashbooardMethod =
              io.grpc.MethodDescriptor.<io.github.venkat1701.rearclang.grpc.userservice.GetUserDashboardRequest, io.github.venkat1701.rearclang.grpc.userservice.UserProgressDashboard>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetUserDashbooard"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  io.github.venkat1701.rearclang.grpc.userservice.GetUserDashboardRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  io.github.venkat1701.rearclang.grpc.userservice.UserProgressDashboard.getDefaultInstance()))
              .setSchemaDescriptor(new UserServiceMethodDescriptorSupplier("GetUserDashbooard"))
              .build();
        }
      }
    }
    return getGetUserDashbooardMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static UserServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<UserServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<UserServiceStub>() {
        @java.lang.Override
        public UserServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new UserServiceStub(channel, callOptions);
        }
      };
    return UserServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static UserServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<UserServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<UserServiceBlockingStub>() {
        @java.lang.Override
        public UserServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new UserServiceBlockingStub(channel, callOptions);
        }
      };
    return UserServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static UserServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<UserServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<UserServiceFutureStub>() {
        @java.lang.Override
        public UserServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new UserServiceFutureStub(channel, callOptions);
        }
      };
    return UserServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void registerUser(io.github.venkat1701.rearclang.grpc.userservice.UserRegistrationRequest request,
        io.grpc.stub.StreamObserver<io.github.venkat1701.rearclang.grpc.userservice.User> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRegisterUserMethod(), responseObserver);
    }

    /**
     */
    default void getUser(io.github.venkat1701.rearclang.grpc.userservice.GetUserRequest request,
        io.grpc.stub.StreamObserver<io.github.venkat1701.rearclang.grpc.userservice.User> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetUserMethod(), responseObserver);
    }

    /**
     */
    default void updateUser(io.github.venkat1701.rearclang.grpc.userservice.UpdateUserRequest request,
        io.grpc.stub.StreamObserver<io.github.venkat1701.rearclang.grpc.userservice.User> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateUserMethod(), responseObserver);
    }

    /**
     */
    default void deleteUser(io.github.venkat1701.rearclang.grpc.userservice.DeleteUserRequest request,
        io.grpc.stub.StreamObserver<io.github.venkat1701.rearclang.grpc.userservice.User> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteUserMethod(), responseObserver);
    }

    /**
     */
    default void updateLearningPreferences(io.github.venkat1701.rearclang.grpc.userservice.UpdateLearningPreferencesRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateLearningPreferencesMethod(), responseObserver);
    }

    /**
     */
    default void getUserDashbooard(io.github.venkat1701.rearclang.grpc.userservice.GetUserDashboardRequest request,
        io.grpc.stub.StreamObserver<io.github.venkat1701.rearclang.grpc.userservice.UserProgressDashboard> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetUserDashbooardMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service UserService.
   */
  public static abstract class UserServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return UserServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service UserService.
   */
  public static final class UserServiceStub
      extends io.grpc.stub.AbstractAsyncStub<UserServiceStub> {
    private UserServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected UserServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new UserServiceStub(channel, callOptions);
    }

    /**
     */
    public void registerUser(io.github.venkat1701.rearclang.grpc.userservice.UserRegistrationRequest request,
        io.grpc.stub.StreamObserver<io.github.venkat1701.rearclang.grpc.userservice.User> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRegisterUserMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getUser(io.github.venkat1701.rearclang.grpc.userservice.GetUserRequest request,
        io.grpc.stub.StreamObserver<io.github.venkat1701.rearclang.grpc.userservice.User> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetUserMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void updateUser(io.github.venkat1701.rearclang.grpc.userservice.UpdateUserRequest request,
        io.grpc.stub.StreamObserver<io.github.venkat1701.rearclang.grpc.userservice.User> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateUserMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void deleteUser(io.github.venkat1701.rearclang.grpc.userservice.DeleteUserRequest request,
        io.grpc.stub.StreamObserver<io.github.venkat1701.rearclang.grpc.userservice.User> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteUserMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void updateLearningPreferences(io.github.venkat1701.rearclang.grpc.userservice.UpdateLearningPreferencesRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateLearningPreferencesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getUserDashbooard(io.github.venkat1701.rearclang.grpc.userservice.GetUserDashboardRequest request,
        io.grpc.stub.StreamObserver<io.github.venkat1701.rearclang.grpc.userservice.UserProgressDashboard> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetUserDashbooardMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service UserService.
   */
  public static final class UserServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<UserServiceBlockingStub> {
    private UserServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected UserServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new UserServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public io.github.venkat1701.rearclang.grpc.userservice.User registerUser(io.github.venkat1701.rearclang.grpc.userservice.UserRegistrationRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRegisterUserMethod(), getCallOptions(), request);
    }

    /**
     */
    public io.github.venkat1701.rearclang.grpc.userservice.User getUser(io.github.venkat1701.rearclang.grpc.userservice.GetUserRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetUserMethod(), getCallOptions(), request);
    }

    /**
     */
    public io.github.venkat1701.rearclang.grpc.userservice.User updateUser(io.github.venkat1701.rearclang.grpc.userservice.UpdateUserRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateUserMethod(), getCallOptions(), request);
    }

    /**
     */
    public io.github.venkat1701.rearclang.grpc.userservice.User deleteUser(io.github.venkat1701.rearclang.grpc.userservice.DeleteUserRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteUserMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.google.protobuf.Empty updateLearningPreferences(io.github.venkat1701.rearclang.grpc.userservice.UpdateLearningPreferencesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateLearningPreferencesMethod(), getCallOptions(), request);
    }

    /**
     */
    public io.github.venkat1701.rearclang.grpc.userservice.UserProgressDashboard getUserDashbooard(io.github.venkat1701.rearclang.grpc.userservice.GetUserDashboardRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetUserDashbooardMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service UserService.
   */
  public static final class UserServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<UserServiceFutureStub> {
    private UserServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected UserServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new UserServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<io.github.venkat1701.rearclang.grpc.userservice.User> registerUser(
        io.github.venkat1701.rearclang.grpc.userservice.UserRegistrationRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRegisterUserMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<io.github.venkat1701.rearclang.grpc.userservice.User> getUser(
        io.github.venkat1701.rearclang.grpc.userservice.GetUserRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetUserMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<io.github.venkat1701.rearclang.grpc.userservice.User> updateUser(
        io.github.venkat1701.rearclang.grpc.userservice.UpdateUserRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateUserMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<io.github.venkat1701.rearclang.grpc.userservice.User> deleteUser(
        io.github.venkat1701.rearclang.grpc.userservice.DeleteUserRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteUserMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> updateLearningPreferences(
        io.github.venkat1701.rearclang.grpc.userservice.UpdateLearningPreferencesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateLearningPreferencesMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<io.github.venkat1701.rearclang.grpc.userservice.UserProgressDashboard> getUserDashbooard(
        io.github.venkat1701.rearclang.grpc.userservice.GetUserDashboardRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetUserDashbooardMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_REGISTER_USER = 0;
  private static final int METHODID_GET_USER = 1;
  private static final int METHODID_UPDATE_USER = 2;
  private static final int METHODID_DELETE_USER = 3;
  private static final int METHODID_UPDATE_LEARNING_PREFERENCES = 4;
  private static final int METHODID_GET_USER_DASHBOOARD = 5;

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
        case METHODID_REGISTER_USER:
          serviceImpl.registerUser((io.github.venkat1701.rearclang.grpc.userservice.UserRegistrationRequest) request,
              (io.grpc.stub.StreamObserver<io.github.venkat1701.rearclang.grpc.userservice.User>) responseObserver);
          break;
        case METHODID_GET_USER:
          serviceImpl.getUser((io.github.venkat1701.rearclang.grpc.userservice.GetUserRequest) request,
              (io.grpc.stub.StreamObserver<io.github.venkat1701.rearclang.grpc.userservice.User>) responseObserver);
          break;
        case METHODID_UPDATE_USER:
          serviceImpl.updateUser((io.github.venkat1701.rearclang.grpc.userservice.UpdateUserRequest) request,
              (io.grpc.stub.StreamObserver<io.github.venkat1701.rearclang.grpc.userservice.User>) responseObserver);
          break;
        case METHODID_DELETE_USER:
          serviceImpl.deleteUser((io.github.venkat1701.rearclang.grpc.userservice.DeleteUserRequest) request,
              (io.grpc.stub.StreamObserver<io.github.venkat1701.rearclang.grpc.userservice.User>) responseObserver);
          break;
        case METHODID_UPDATE_LEARNING_PREFERENCES:
          serviceImpl.updateLearningPreferences((io.github.venkat1701.rearclang.grpc.userservice.UpdateLearningPreferencesRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_GET_USER_DASHBOOARD:
          serviceImpl.getUserDashbooard((io.github.venkat1701.rearclang.grpc.userservice.GetUserDashboardRequest) request,
              (io.grpc.stub.StreamObserver<io.github.venkat1701.rearclang.grpc.userservice.UserProgressDashboard>) responseObserver);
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
          getRegisterUserMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              io.github.venkat1701.rearclang.grpc.userservice.UserRegistrationRequest,
              io.github.venkat1701.rearclang.grpc.userservice.User>(
                service, METHODID_REGISTER_USER)))
        .addMethod(
          getGetUserMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              io.github.venkat1701.rearclang.grpc.userservice.GetUserRequest,
              io.github.venkat1701.rearclang.grpc.userservice.User>(
                service, METHODID_GET_USER)))
        .addMethod(
          getUpdateUserMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              io.github.venkat1701.rearclang.grpc.userservice.UpdateUserRequest,
              io.github.venkat1701.rearclang.grpc.userservice.User>(
                service, METHODID_UPDATE_USER)))
        .addMethod(
          getDeleteUserMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              io.github.venkat1701.rearclang.grpc.userservice.DeleteUserRequest,
              io.github.venkat1701.rearclang.grpc.userservice.User>(
                service, METHODID_DELETE_USER)))
        .addMethod(
          getUpdateLearningPreferencesMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              io.github.venkat1701.rearclang.grpc.userservice.UpdateLearningPreferencesRequest,
              com.google.protobuf.Empty>(
                service, METHODID_UPDATE_LEARNING_PREFERENCES)))
        .addMethod(
          getGetUserDashbooardMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              io.github.venkat1701.rearclang.grpc.userservice.GetUserDashboardRequest,
              io.github.venkat1701.rearclang.grpc.userservice.UserProgressDashboard>(
                service, METHODID_GET_USER_DASHBOOARD)))
        .build();
  }

  private static abstract class UserServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    UserServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return io.github.venkat1701.rearclang.grpc.userservice.UserServiceOuter.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("UserService");
    }
  }

  private static final class UserServiceFileDescriptorSupplier
      extends UserServiceBaseDescriptorSupplier {
    UserServiceFileDescriptorSupplier() {}
  }

  private static final class UserServiceMethodDescriptorSupplier
      extends UserServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    UserServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (UserServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new UserServiceFileDescriptorSupplier())
              .addMethod(getRegisterUserMethod())
              .addMethod(getGetUserMethod())
              .addMethod(getUpdateUserMethod())
              .addMethod(getDeleteUserMethod())
              .addMethod(getUpdateLearningPreferencesMethod())
              .addMethod(getGetUserDashbooardMethod())
              .build();
        }
      }
    }
    return result;
  }
}
