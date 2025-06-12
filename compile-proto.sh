#!/bin/bash

# Configurations
PROTO_SRC_DIR="src/main/java/io/github/venkat1701/rearclang/proto"
JAVA_OUT_DIR="src/main/java"

# Hardcoded full Unix-style path to plugin
GRPC_JAVA_PLUGIN="/c/Users/krish/Downloads/protoc-gen-grpc-java.exe"

# Message proto
protoc \
  -I="$PROTO_SRC_DIR" \
  --java_out="$JAVA_OUT_DIR" \
  --plugin=protoc-gen-grpc-java="$GRPC_JAVA_PLUGIN" \
  --grpc-java_out="$JAVA_OUT_DIR" \
  "$PROTO_SRC_DIR/messages/message.proto"

# Auth proto
protoc \
  -I="$PROTO_SRC_DIR" \
  --java_out="$JAVA_OUT_DIR" \
  --plugin=protoc-gen-grpc-java="$GRPC_JAVA_PLUGIN" \
  --grpc-java_out="$JAVA_OUT_DIR" \
  "$PROTO_SRC_DIR/auth/auth.proto"

# Courses proto
protoc \
  -I="$PROTO_SRC_DIR" \
  --java_out="$JAVA_OUT_DIR" \
  --plugin=protoc-gen-grpc-java="$GRPC_JAVA_PLUGIN" \
  --grpc-java_out="$JAVA_OUT_DIR" \
  "$PROTO_SRC_DIR/courses/courses.proto"

# Enrollment proto
protoc \
  -I="$PROTO_SRC_DIR" \
  --java_out="$JAVA_OUT_DIR" \
  --plugin=protoc-gen-grpc-java="$GRPC_JAVA_PLUGIN" \
  --grpc-java_out="$JAVA_OUT_DIR" \
  "$PROTO_SRC_DIR/enrollment/enrollment.proto"

# Progress proto
protoc \
  -I="$PROTO_SRC_DIR" \
  --java_out="$JAVA_OUT_DIR" \
  --plugin=protoc-gen-grpc-java="$GRPC_JAVA_PLUGIN" \
  --grpc-java_out="$JAVA_OUT_DIR" \
  "$PROTO_SRC_DIR/progress/progress.proto"

# User Service proto
protoc \
  -I="$PROTO_SRC_DIR" \
  --java_out="$JAVA_OUT_DIR" \
  --plugin=protoc-gen-grpc-java="$GRPC_JAVA_PLUGIN" \
  --grpc-java_out="$JAVA_OUT_DIR" \
  "$PROTO_SRC_DIR/users/userservice.proto"
