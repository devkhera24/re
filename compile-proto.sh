

#configurations
PROTO_SRC_DIR="src/main/java/io/github/venkat1701/rearclang/proto"
JAVA_OUT_DIR="src/main/java"
PROTOC_VERSION="4.30.2"

protoc \
  -I="${PROTO_SRC_DIR}" \
  --java_out="${JAVA_OUT_DIR}" \
  "${PROTO_SRC_DIR}"/messages/message.proto

protoc \
  -I="${PROTO_SRC_DIR}" \
  --java_out="${JAVA_OUT_DIR}" \
  "${PROTO_SRC_DIR}"/auth/auth.proto

protoc \
  -I="${PROTO_SRC_DIR}" \
  --java_out="${JAVA_OUT_DIR}" \
  "${PROTO_SRC_DIR}"/courses/courses.proto

protoc \
  -I="${PROTO_SRC_DIR}" \
  --java_out="${JAVA_OUT_DIR}" \
  "${PROTO_SRC_DIR}"/enrollment/enrollment.proto

protoc \
  -I="${PROTO_SRC_DIR}" \
  --java_out="${JAVA_OUT_DIR}" \
  "${PROTO_SRC_DIR}"/progress/progress.proto

protoc \
  -I="${PROTO_SRC_DIR}" \
  --java_out="${JAVA_OUT_DIR}" \
  "${PROTO_SRC_DIR}"/users/userservice.proto