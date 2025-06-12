package io.github.venkat1701.rearclang.grpc.courses;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.64.0)",
    comments = "Source: courses/courses.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class CourseServiceGrpc {

  private CourseServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "rearclang.CourseService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.courses.CreateCourseRequest,
      io.github.venkat1701.rearclang.grpc.courses.Course> getCreateCourseMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateCourse",
      requestType = io.github.venkat1701.rearclang.grpc.courses.CreateCourseRequest.class,
      responseType = io.github.venkat1701.rearclang.grpc.courses.Course.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.courses.CreateCourseRequest,
      io.github.venkat1701.rearclang.grpc.courses.Course> getCreateCourseMethod() {
    io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.courses.CreateCourseRequest, io.github.venkat1701.rearclang.grpc.courses.Course> getCreateCourseMethod;
    if ((getCreateCourseMethod = CourseServiceGrpc.getCreateCourseMethod) == null) {
      synchronized (CourseServiceGrpc.class) {
        if ((getCreateCourseMethod = CourseServiceGrpc.getCreateCourseMethod) == null) {
          CourseServiceGrpc.getCreateCourseMethod = getCreateCourseMethod =
              io.grpc.MethodDescriptor.<io.github.venkat1701.rearclang.grpc.courses.CreateCourseRequest, io.github.venkat1701.rearclang.grpc.courses.Course>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateCourse"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  io.github.venkat1701.rearclang.grpc.courses.CreateCourseRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  io.github.venkat1701.rearclang.grpc.courses.Course.getDefaultInstance()))
              .setSchemaDescriptor(new CourseServiceMethodDescriptorSupplier("CreateCourse"))
              .build();
        }
      }
    }
    return getCreateCourseMethod;
  }

  private static volatile io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.courses.GetCoursesRequest,
      io.github.venkat1701.rearclang.grpc.courses.GetCoursesResponse> getGetCoursesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetCourses",
      requestType = io.github.venkat1701.rearclang.grpc.courses.GetCoursesRequest.class,
      responseType = io.github.venkat1701.rearclang.grpc.courses.GetCoursesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.courses.GetCoursesRequest,
      io.github.venkat1701.rearclang.grpc.courses.GetCoursesResponse> getGetCoursesMethod() {
    io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.courses.GetCoursesRequest, io.github.venkat1701.rearclang.grpc.courses.GetCoursesResponse> getGetCoursesMethod;
    if ((getGetCoursesMethod = CourseServiceGrpc.getGetCoursesMethod) == null) {
      synchronized (CourseServiceGrpc.class) {
        if ((getGetCoursesMethod = CourseServiceGrpc.getGetCoursesMethod) == null) {
          CourseServiceGrpc.getGetCoursesMethod = getGetCoursesMethod =
              io.grpc.MethodDescriptor.<io.github.venkat1701.rearclang.grpc.courses.GetCoursesRequest, io.github.venkat1701.rearclang.grpc.courses.GetCoursesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetCourses"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  io.github.venkat1701.rearclang.grpc.courses.GetCoursesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  io.github.venkat1701.rearclang.grpc.courses.GetCoursesResponse.getDefaultInstance()))
              .setSchemaDescriptor(new CourseServiceMethodDescriptorSupplier("GetCourses"))
              .build();
        }
      }
    }
    return getGetCoursesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.courses.GetCourseRequest,
      io.github.venkat1701.rearclang.grpc.courses.Course> getGetCourseMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetCourse",
      requestType = io.github.venkat1701.rearclang.grpc.courses.GetCourseRequest.class,
      responseType = io.github.venkat1701.rearclang.grpc.courses.Course.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.courses.GetCourseRequest,
      io.github.venkat1701.rearclang.grpc.courses.Course> getGetCourseMethod() {
    io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.courses.GetCourseRequest, io.github.venkat1701.rearclang.grpc.courses.Course> getGetCourseMethod;
    if ((getGetCourseMethod = CourseServiceGrpc.getGetCourseMethod) == null) {
      synchronized (CourseServiceGrpc.class) {
        if ((getGetCourseMethod = CourseServiceGrpc.getGetCourseMethod) == null) {
          CourseServiceGrpc.getGetCourseMethod = getGetCourseMethod =
              io.grpc.MethodDescriptor.<io.github.venkat1701.rearclang.grpc.courses.GetCourseRequest, io.github.venkat1701.rearclang.grpc.courses.Course>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetCourse"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  io.github.venkat1701.rearclang.grpc.courses.GetCourseRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  io.github.venkat1701.rearclang.grpc.courses.Course.getDefaultInstance()))
              .setSchemaDescriptor(new CourseServiceMethodDescriptorSupplier("GetCourse"))
              .build();
        }
      }
    }
    return getGetCourseMethod;
  }

  private static volatile io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.courses.UpdateCourseRequest,
      io.github.venkat1701.rearclang.grpc.courses.Course> getUpdateCourseMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateCourse",
      requestType = io.github.venkat1701.rearclang.grpc.courses.UpdateCourseRequest.class,
      responseType = io.github.venkat1701.rearclang.grpc.courses.Course.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.courses.UpdateCourseRequest,
      io.github.venkat1701.rearclang.grpc.courses.Course> getUpdateCourseMethod() {
    io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.courses.UpdateCourseRequest, io.github.venkat1701.rearclang.grpc.courses.Course> getUpdateCourseMethod;
    if ((getUpdateCourseMethod = CourseServiceGrpc.getUpdateCourseMethod) == null) {
      synchronized (CourseServiceGrpc.class) {
        if ((getUpdateCourseMethod = CourseServiceGrpc.getUpdateCourseMethod) == null) {
          CourseServiceGrpc.getUpdateCourseMethod = getUpdateCourseMethod =
              io.grpc.MethodDescriptor.<io.github.venkat1701.rearclang.grpc.courses.UpdateCourseRequest, io.github.venkat1701.rearclang.grpc.courses.Course>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateCourse"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  io.github.venkat1701.rearclang.grpc.courses.UpdateCourseRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  io.github.venkat1701.rearclang.grpc.courses.Course.getDefaultInstance()))
              .setSchemaDescriptor(new CourseServiceMethodDescriptorSupplier("UpdateCourse"))
              .build();
        }
      }
    }
    return getUpdateCourseMethod;
  }

  private static volatile io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.courses.DeleteCourseRequest,
      io.github.venkat1701.rearclang.grpc.courses.Course> getDeleteCourseMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteCourse",
      requestType = io.github.venkat1701.rearclang.grpc.courses.DeleteCourseRequest.class,
      responseType = io.github.venkat1701.rearclang.grpc.courses.Course.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.courses.DeleteCourseRequest,
      io.github.venkat1701.rearclang.grpc.courses.Course> getDeleteCourseMethod() {
    io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.courses.DeleteCourseRequest, io.github.venkat1701.rearclang.grpc.courses.Course> getDeleteCourseMethod;
    if ((getDeleteCourseMethod = CourseServiceGrpc.getDeleteCourseMethod) == null) {
      synchronized (CourseServiceGrpc.class) {
        if ((getDeleteCourseMethod = CourseServiceGrpc.getDeleteCourseMethod) == null) {
          CourseServiceGrpc.getDeleteCourseMethod = getDeleteCourseMethod =
              io.grpc.MethodDescriptor.<io.github.venkat1701.rearclang.grpc.courses.DeleteCourseRequest, io.github.venkat1701.rearclang.grpc.courses.Course>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteCourse"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  io.github.venkat1701.rearclang.grpc.courses.DeleteCourseRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  io.github.venkat1701.rearclang.grpc.courses.Course.getDefaultInstance()))
              .setSchemaDescriptor(new CourseServiceMethodDescriptorSupplier("DeleteCourse"))
              .build();
        }
      }
    }
    return getDeleteCourseMethod;
  }

  private static volatile io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.courses.PublishCourseRequest,
      com.google.protobuf.Empty> getPublishCourseMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PublishCourse",
      requestType = io.github.venkat1701.rearclang.grpc.courses.PublishCourseRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.courses.PublishCourseRequest,
      com.google.protobuf.Empty> getPublishCourseMethod() {
    io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.courses.PublishCourseRequest, com.google.protobuf.Empty> getPublishCourseMethod;
    if ((getPublishCourseMethod = CourseServiceGrpc.getPublishCourseMethod) == null) {
      synchronized (CourseServiceGrpc.class) {
        if ((getPublishCourseMethod = CourseServiceGrpc.getPublishCourseMethod) == null) {
          CourseServiceGrpc.getPublishCourseMethod = getPublishCourseMethod =
              io.grpc.MethodDescriptor.<io.github.venkat1701.rearclang.grpc.courses.PublishCourseRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PublishCourse"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  io.github.venkat1701.rearclang.grpc.courses.PublishCourseRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new CourseServiceMethodDescriptorSupplier("PublishCourse"))
              .build();
        }
      }
    }
    return getPublishCourseMethod;
  }

  private static volatile io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.courses.UnpublishCourseRequest,
      com.google.protobuf.Empty> getUnpublishCourseMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UnpublishCourse",
      requestType = io.github.venkat1701.rearclang.grpc.courses.UnpublishCourseRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.courses.UnpublishCourseRequest,
      com.google.protobuf.Empty> getUnpublishCourseMethod() {
    io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.courses.UnpublishCourseRequest, com.google.protobuf.Empty> getUnpublishCourseMethod;
    if ((getUnpublishCourseMethod = CourseServiceGrpc.getUnpublishCourseMethod) == null) {
      synchronized (CourseServiceGrpc.class) {
        if ((getUnpublishCourseMethod = CourseServiceGrpc.getUnpublishCourseMethod) == null) {
          CourseServiceGrpc.getUnpublishCourseMethod = getUnpublishCourseMethod =
              io.grpc.MethodDescriptor.<io.github.venkat1701.rearclang.grpc.courses.UnpublishCourseRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UnpublishCourse"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  io.github.venkat1701.rearclang.grpc.courses.UnpublishCourseRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new CourseServiceMethodDescriptorSupplier("UnpublishCourse"))
              .build();
        }
      }
    }
    return getUnpublishCourseMethod;
  }

  private static volatile io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.courses.AddTopicRequest,
      io.github.venkat1701.rearclang.grpc.messages.Topic> getAddTopicToCourseMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "AddTopicToCourse",
      requestType = io.github.venkat1701.rearclang.grpc.courses.AddTopicRequest.class,
      responseType = io.github.venkat1701.rearclang.grpc.messages.Topic.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.courses.AddTopicRequest,
      io.github.venkat1701.rearclang.grpc.messages.Topic> getAddTopicToCourseMethod() {
    io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.courses.AddTopicRequest, io.github.venkat1701.rearclang.grpc.messages.Topic> getAddTopicToCourseMethod;
    if ((getAddTopicToCourseMethod = CourseServiceGrpc.getAddTopicToCourseMethod) == null) {
      synchronized (CourseServiceGrpc.class) {
        if ((getAddTopicToCourseMethod = CourseServiceGrpc.getAddTopicToCourseMethod) == null) {
          CourseServiceGrpc.getAddTopicToCourseMethod = getAddTopicToCourseMethod =
              io.grpc.MethodDescriptor.<io.github.venkat1701.rearclang.grpc.courses.AddTopicRequest, io.github.venkat1701.rearclang.grpc.messages.Topic>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "AddTopicToCourse"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  io.github.venkat1701.rearclang.grpc.courses.AddTopicRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  io.github.venkat1701.rearclang.grpc.messages.Topic.getDefaultInstance()))
              .setSchemaDescriptor(new CourseServiceMethodDescriptorSupplier("AddTopicToCourse"))
              .build();
        }
      }
    }
    return getAddTopicToCourseMethod;
  }

  private static volatile io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.courses.GetRecommendedCoursesRequest,
      io.github.venkat1701.rearclang.grpc.courses.GetCoursesResponse> getGetRecommendedCoursesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetRecommendedCourses",
      requestType = io.github.venkat1701.rearclang.grpc.courses.GetRecommendedCoursesRequest.class,
      responseType = io.github.venkat1701.rearclang.grpc.courses.GetCoursesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.courses.GetRecommendedCoursesRequest,
      io.github.venkat1701.rearclang.grpc.courses.GetCoursesResponse> getGetRecommendedCoursesMethod() {
    io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.courses.GetRecommendedCoursesRequest, io.github.venkat1701.rearclang.grpc.courses.GetCoursesResponse> getGetRecommendedCoursesMethod;
    if ((getGetRecommendedCoursesMethod = CourseServiceGrpc.getGetRecommendedCoursesMethod) == null) {
      synchronized (CourseServiceGrpc.class) {
        if ((getGetRecommendedCoursesMethod = CourseServiceGrpc.getGetRecommendedCoursesMethod) == null) {
          CourseServiceGrpc.getGetRecommendedCoursesMethod = getGetRecommendedCoursesMethod =
              io.grpc.MethodDescriptor.<io.github.venkat1701.rearclang.grpc.courses.GetRecommendedCoursesRequest, io.github.venkat1701.rearclang.grpc.courses.GetCoursesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetRecommendedCourses"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  io.github.venkat1701.rearclang.grpc.courses.GetRecommendedCoursesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  io.github.venkat1701.rearclang.grpc.courses.GetCoursesResponse.getDefaultInstance()))
              .setSchemaDescriptor(new CourseServiceMethodDescriptorSupplier("GetRecommendedCourses"))
              .build();
        }
      }
    }
    return getGetRecommendedCoursesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.courses.GetSubtopicRequest,
      io.github.venkat1701.rearclang.grpc.messages.Subtopic> getGetSubtopicMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetSubtopic",
      requestType = io.github.venkat1701.rearclang.grpc.courses.GetSubtopicRequest.class,
      responseType = io.github.venkat1701.rearclang.grpc.messages.Subtopic.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.courses.GetSubtopicRequest,
      io.github.venkat1701.rearclang.grpc.messages.Subtopic> getGetSubtopicMethod() {
    io.grpc.MethodDescriptor<io.github.venkat1701.rearclang.grpc.courses.GetSubtopicRequest, io.github.venkat1701.rearclang.grpc.messages.Subtopic> getGetSubtopicMethod;
    if ((getGetSubtopicMethod = CourseServiceGrpc.getGetSubtopicMethod) == null) {
      synchronized (CourseServiceGrpc.class) {
        if ((getGetSubtopicMethod = CourseServiceGrpc.getGetSubtopicMethod) == null) {
          CourseServiceGrpc.getGetSubtopicMethod = getGetSubtopicMethod =
              io.grpc.MethodDescriptor.<io.github.venkat1701.rearclang.grpc.courses.GetSubtopicRequest, io.github.venkat1701.rearclang.grpc.messages.Subtopic>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetSubtopic"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  io.github.venkat1701.rearclang.grpc.courses.GetSubtopicRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  io.github.venkat1701.rearclang.grpc.messages.Subtopic.getDefaultInstance()))
              .setSchemaDescriptor(new CourseServiceMethodDescriptorSupplier("GetSubtopic"))
              .build();
        }
      }
    }
    return getGetSubtopicMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static CourseServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CourseServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CourseServiceStub>() {
        @java.lang.Override
        public CourseServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CourseServiceStub(channel, callOptions);
        }
      };
    return CourseServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static CourseServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CourseServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CourseServiceBlockingStub>() {
        @java.lang.Override
        public CourseServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CourseServiceBlockingStub(channel, callOptions);
        }
      };
    return CourseServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static CourseServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CourseServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CourseServiceFutureStub>() {
        @java.lang.Override
        public CourseServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CourseServiceFutureStub(channel, callOptions);
        }
      };
    return CourseServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void createCourse(io.github.venkat1701.rearclang.grpc.courses.CreateCourseRequest request,
        io.grpc.stub.StreamObserver<io.github.venkat1701.rearclang.grpc.courses.Course> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateCourseMethod(), responseObserver);
    }

    /**
     */
    default void getCourses(io.github.venkat1701.rearclang.grpc.courses.GetCoursesRequest request,
        io.grpc.stub.StreamObserver<io.github.venkat1701.rearclang.grpc.courses.GetCoursesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetCoursesMethod(), responseObserver);
    }

    /**
     */
    default void getCourse(io.github.venkat1701.rearclang.grpc.courses.GetCourseRequest request,
        io.grpc.stub.StreamObserver<io.github.venkat1701.rearclang.grpc.courses.Course> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetCourseMethod(), responseObserver);
    }

    /**
     */
    default void updateCourse(io.github.venkat1701.rearclang.grpc.courses.UpdateCourseRequest request,
        io.grpc.stub.StreamObserver<io.github.venkat1701.rearclang.grpc.courses.Course> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateCourseMethod(), responseObserver);
    }

    /**
     */
    default void deleteCourse(io.github.venkat1701.rearclang.grpc.courses.DeleteCourseRequest request,
        io.grpc.stub.StreamObserver<io.github.venkat1701.rearclang.grpc.courses.Course> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteCourseMethod(), responseObserver);
    }

    /**
     */
    default void publishCourse(io.github.venkat1701.rearclang.grpc.courses.PublishCourseRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPublishCourseMethod(), responseObserver);
    }

    /**
     */
    default void unpublishCourse(io.github.venkat1701.rearclang.grpc.courses.UnpublishCourseRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUnpublishCourseMethod(), responseObserver);
    }

    /**
     */
    default void addTopicToCourse(io.github.venkat1701.rearclang.grpc.courses.AddTopicRequest request,
        io.grpc.stub.StreamObserver<io.github.venkat1701.rearclang.grpc.messages.Topic> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAddTopicToCourseMethod(), responseObserver);
    }

    /**
     */
    default void getRecommendedCourses(io.github.venkat1701.rearclang.grpc.courses.GetRecommendedCoursesRequest request,
        io.grpc.stub.StreamObserver<io.github.venkat1701.rearclang.grpc.courses.GetCoursesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetRecommendedCoursesMethod(), responseObserver);
    }

    /**
     */
    default void getSubtopic(io.github.venkat1701.rearclang.grpc.courses.GetSubtopicRequest request,
        io.grpc.stub.StreamObserver<io.github.venkat1701.rearclang.grpc.messages.Subtopic> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetSubtopicMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service CourseService.
   */
  public static abstract class CourseServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return CourseServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service CourseService.
   */
  public static final class CourseServiceStub
      extends io.grpc.stub.AbstractAsyncStub<CourseServiceStub> {
    private CourseServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CourseServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CourseServiceStub(channel, callOptions);
    }

    /**
     */
    public void createCourse(io.github.venkat1701.rearclang.grpc.courses.CreateCourseRequest request,
        io.grpc.stub.StreamObserver<io.github.venkat1701.rearclang.grpc.courses.Course> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateCourseMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getCourses(io.github.venkat1701.rearclang.grpc.courses.GetCoursesRequest request,
        io.grpc.stub.StreamObserver<io.github.venkat1701.rearclang.grpc.courses.GetCoursesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetCoursesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getCourse(io.github.venkat1701.rearclang.grpc.courses.GetCourseRequest request,
        io.grpc.stub.StreamObserver<io.github.venkat1701.rearclang.grpc.courses.Course> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetCourseMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void updateCourse(io.github.venkat1701.rearclang.grpc.courses.UpdateCourseRequest request,
        io.grpc.stub.StreamObserver<io.github.venkat1701.rearclang.grpc.courses.Course> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateCourseMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void deleteCourse(io.github.venkat1701.rearclang.grpc.courses.DeleteCourseRequest request,
        io.grpc.stub.StreamObserver<io.github.venkat1701.rearclang.grpc.courses.Course> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteCourseMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void publishCourse(io.github.venkat1701.rearclang.grpc.courses.PublishCourseRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPublishCourseMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void unpublishCourse(io.github.venkat1701.rearclang.grpc.courses.UnpublishCourseRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUnpublishCourseMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void addTopicToCourse(io.github.venkat1701.rearclang.grpc.courses.AddTopicRequest request,
        io.grpc.stub.StreamObserver<io.github.venkat1701.rearclang.grpc.messages.Topic> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAddTopicToCourseMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getRecommendedCourses(io.github.venkat1701.rearclang.grpc.courses.GetRecommendedCoursesRequest request,
        io.grpc.stub.StreamObserver<io.github.venkat1701.rearclang.grpc.courses.GetCoursesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetRecommendedCoursesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getSubtopic(io.github.venkat1701.rearclang.grpc.courses.GetSubtopicRequest request,
        io.grpc.stub.StreamObserver<io.github.venkat1701.rearclang.grpc.messages.Subtopic> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetSubtopicMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service CourseService.
   */
  public static final class CourseServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<CourseServiceBlockingStub> {
    private CourseServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CourseServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CourseServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public io.github.venkat1701.rearclang.grpc.courses.Course createCourse(io.github.venkat1701.rearclang.grpc.courses.CreateCourseRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateCourseMethod(), getCallOptions(), request);
    }

    /**
     */
    public io.github.venkat1701.rearclang.grpc.courses.GetCoursesResponse getCourses(io.github.venkat1701.rearclang.grpc.courses.GetCoursesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetCoursesMethod(), getCallOptions(), request);
    }

    /**
     */
    public io.github.venkat1701.rearclang.grpc.courses.Course getCourse(io.github.venkat1701.rearclang.grpc.courses.GetCourseRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetCourseMethod(), getCallOptions(), request);
    }

    /**
     */
    public io.github.venkat1701.rearclang.grpc.courses.Course updateCourse(io.github.venkat1701.rearclang.grpc.courses.UpdateCourseRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateCourseMethod(), getCallOptions(), request);
    }

    /**
     */
    public io.github.venkat1701.rearclang.grpc.courses.Course deleteCourse(io.github.venkat1701.rearclang.grpc.courses.DeleteCourseRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteCourseMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.google.protobuf.Empty publishCourse(io.github.venkat1701.rearclang.grpc.courses.PublishCourseRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPublishCourseMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.google.protobuf.Empty unpublishCourse(io.github.venkat1701.rearclang.grpc.courses.UnpublishCourseRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUnpublishCourseMethod(), getCallOptions(), request);
    }

    /**
     */
    public io.github.venkat1701.rearclang.grpc.messages.Topic addTopicToCourse(io.github.venkat1701.rearclang.grpc.courses.AddTopicRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAddTopicToCourseMethod(), getCallOptions(), request);
    }

    /**
     */
    public io.github.venkat1701.rearclang.grpc.courses.GetCoursesResponse getRecommendedCourses(io.github.venkat1701.rearclang.grpc.courses.GetRecommendedCoursesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetRecommendedCoursesMethod(), getCallOptions(), request);
    }

    /**
     */
    public io.github.venkat1701.rearclang.grpc.messages.Subtopic getSubtopic(io.github.venkat1701.rearclang.grpc.courses.GetSubtopicRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetSubtopicMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service CourseService.
   */
  public static final class CourseServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<CourseServiceFutureStub> {
    private CourseServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CourseServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CourseServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<io.github.venkat1701.rearclang.grpc.courses.Course> createCourse(
        io.github.venkat1701.rearclang.grpc.courses.CreateCourseRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateCourseMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<io.github.venkat1701.rearclang.grpc.courses.GetCoursesResponse> getCourses(
        io.github.venkat1701.rearclang.grpc.courses.GetCoursesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetCoursesMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<io.github.venkat1701.rearclang.grpc.courses.Course> getCourse(
        io.github.venkat1701.rearclang.grpc.courses.GetCourseRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetCourseMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<io.github.venkat1701.rearclang.grpc.courses.Course> updateCourse(
        io.github.venkat1701.rearclang.grpc.courses.UpdateCourseRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateCourseMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<io.github.venkat1701.rearclang.grpc.courses.Course> deleteCourse(
        io.github.venkat1701.rearclang.grpc.courses.DeleteCourseRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteCourseMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> publishCourse(
        io.github.venkat1701.rearclang.grpc.courses.PublishCourseRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPublishCourseMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> unpublishCourse(
        io.github.venkat1701.rearclang.grpc.courses.UnpublishCourseRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUnpublishCourseMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<io.github.venkat1701.rearclang.grpc.messages.Topic> addTopicToCourse(
        io.github.venkat1701.rearclang.grpc.courses.AddTopicRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAddTopicToCourseMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<io.github.venkat1701.rearclang.grpc.courses.GetCoursesResponse> getRecommendedCourses(
        io.github.venkat1701.rearclang.grpc.courses.GetRecommendedCoursesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetRecommendedCoursesMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<io.github.venkat1701.rearclang.grpc.messages.Subtopic> getSubtopic(
        io.github.venkat1701.rearclang.grpc.courses.GetSubtopicRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetSubtopicMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CREATE_COURSE = 0;
  private static final int METHODID_GET_COURSES = 1;
  private static final int METHODID_GET_COURSE = 2;
  private static final int METHODID_UPDATE_COURSE = 3;
  private static final int METHODID_DELETE_COURSE = 4;
  private static final int METHODID_PUBLISH_COURSE = 5;
  private static final int METHODID_UNPUBLISH_COURSE = 6;
  private static final int METHODID_ADD_TOPIC_TO_COURSE = 7;
  private static final int METHODID_GET_RECOMMENDED_COURSES = 8;
  private static final int METHODID_GET_SUBTOPIC = 9;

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
        case METHODID_CREATE_COURSE:
          serviceImpl.createCourse((io.github.venkat1701.rearclang.grpc.courses.CreateCourseRequest) request,
              (io.grpc.stub.StreamObserver<io.github.venkat1701.rearclang.grpc.courses.Course>) responseObserver);
          break;
        case METHODID_GET_COURSES:
          serviceImpl.getCourses((io.github.venkat1701.rearclang.grpc.courses.GetCoursesRequest) request,
              (io.grpc.stub.StreamObserver<io.github.venkat1701.rearclang.grpc.courses.GetCoursesResponse>) responseObserver);
          break;
        case METHODID_GET_COURSE:
          serviceImpl.getCourse((io.github.venkat1701.rearclang.grpc.courses.GetCourseRequest) request,
              (io.grpc.stub.StreamObserver<io.github.venkat1701.rearclang.grpc.courses.Course>) responseObserver);
          break;
        case METHODID_UPDATE_COURSE:
          serviceImpl.updateCourse((io.github.venkat1701.rearclang.grpc.courses.UpdateCourseRequest) request,
              (io.grpc.stub.StreamObserver<io.github.venkat1701.rearclang.grpc.courses.Course>) responseObserver);
          break;
        case METHODID_DELETE_COURSE:
          serviceImpl.deleteCourse((io.github.venkat1701.rearclang.grpc.courses.DeleteCourseRequest) request,
              (io.grpc.stub.StreamObserver<io.github.venkat1701.rearclang.grpc.courses.Course>) responseObserver);
          break;
        case METHODID_PUBLISH_COURSE:
          serviceImpl.publishCourse((io.github.venkat1701.rearclang.grpc.courses.PublishCourseRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_UNPUBLISH_COURSE:
          serviceImpl.unpublishCourse((io.github.venkat1701.rearclang.grpc.courses.UnpublishCourseRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_ADD_TOPIC_TO_COURSE:
          serviceImpl.addTopicToCourse((io.github.venkat1701.rearclang.grpc.courses.AddTopicRequest) request,
              (io.grpc.stub.StreamObserver<io.github.venkat1701.rearclang.grpc.messages.Topic>) responseObserver);
          break;
        case METHODID_GET_RECOMMENDED_COURSES:
          serviceImpl.getRecommendedCourses((io.github.venkat1701.rearclang.grpc.courses.GetRecommendedCoursesRequest) request,
              (io.grpc.stub.StreamObserver<io.github.venkat1701.rearclang.grpc.courses.GetCoursesResponse>) responseObserver);
          break;
        case METHODID_GET_SUBTOPIC:
          serviceImpl.getSubtopic((io.github.venkat1701.rearclang.grpc.courses.GetSubtopicRequest) request,
              (io.grpc.stub.StreamObserver<io.github.venkat1701.rearclang.grpc.messages.Subtopic>) responseObserver);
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
          getCreateCourseMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              io.github.venkat1701.rearclang.grpc.courses.CreateCourseRequest,
              io.github.venkat1701.rearclang.grpc.courses.Course>(
                service, METHODID_CREATE_COURSE)))
        .addMethod(
          getGetCoursesMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              io.github.venkat1701.rearclang.grpc.courses.GetCoursesRequest,
              io.github.venkat1701.rearclang.grpc.courses.GetCoursesResponse>(
                service, METHODID_GET_COURSES)))
        .addMethod(
          getGetCourseMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              io.github.venkat1701.rearclang.grpc.courses.GetCourseRequest,
              io.github.venkat1701.rearclang.grpc.courses.Course>(
                service, METHODID_GET_COURSE)))
        .addMethod(
          getUpdateCourseMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              io.github.venkat1701.rearclang.grpc.courses.UpdateCourseRequest,
              io.github.venkat1701.rearclang.grpc.courses.Course>(
                service, METHODID_UPDATE_COURSE)))
        .addMethod(
          getDeleteCourseMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              io.github.venkat1701.rearclang.grpc.courses.DeleteCourseRequest,
              io.github.venkat1701.rearclang.grpc.courses.Course>(
                service, METHODID_DELETE_COURSE)))
        .addMethod(
          getPublishCourseMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              io.github.venkat1701.rearclang.grpc.courses.PublishCourseRequest,
              com.google.protobuf.Empty>(
                service, METHODID_PUBLISH_COURSE)))
        .addMethod(
          getUnpublishCourseMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              io.github.venkat1701.rearclang.grpc.courses.UnpublishCourseRequest,
              com.google.protobuf.Empty>(
                service, METHODID_UNPUBLISH_COURSE)))
        .addMethod(
          getAddTopicToCourseMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              io.github.venkat1701.rearclang.grpc.courses.AddTopicRequest,
              io.github.venkat1701.rearclang.grpc.messages.Topic>(
                service, METHODID_ADD_TOPIC_TO_COURSE)))
        .addMethod(
          getGetRecommendedCoursesMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              io.github.venkat1701.rearclang.grpc.courses.GetRecommendedCoursesRequest,
              io.github.venkat1701.rearclang.grpc.courses.GetCoursesResponse>(
                service, METHODID_GET_RECOMMENDED_COURSES)))
        .addMethod(
          getGetSubtopicMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              io.github.venkat1701.rearclang.grpc.courses.GetSubtopicRequest,
              io.github.venkat1701.rearclang.grpc.messages.Subtopic>(
                service, METHODID_GET_SUBTOPIC)))
        .build();
  }

  private static abstract class CourseServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    CourseServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return io.github.venkat1701.rearclang.grpc.courses.CourseServiceOuter.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("CourseService");
    }
  }

  private static final class CourseServiceFileDescriptorSupplier
      extends CourseServiceBaseDescriptorSupplier {
    CourseServiceFileDescriptorSupplier() {}
  }

  private static final class CourseServiceMethodDescriptorSupplier
      extends CourseServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    CourseServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (CourseServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new CourseServiceFileDescriptorSupplier())
              .addMethod(getCreateCourseMethod())
              .addMethod(getGetCoursesMethod())
              .addMethod(getGetCourseMethod())
              .addMethod(getUpdateCourseMethod())
              .addMethod(getDeleteCourseMethod())
              .addMethod(getPublishCourseMethod())
              .addMethod(getUnpublishCourseMethod())
              .addMethod(getAddTopicToCourseMethod())
              .addMethod(getGetRecommendedCoursesMethod())
              .addMethod(getGetSubtopicMethod())
              .build();
        }
      }
    }
    return result;
  }
}
