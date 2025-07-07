package io.github.venkat1701.rearclang.infrastructure.grpc;

import java.util.concurrent.CompletionException;

import jakarta.validation.ConstraintViolationException;

import org.springframework.dao.DataAccessException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Component;

import io.grpc.ForwardingServerCall;
import io.grpc.ForwardingServerCallListener;
import io.grpc.Metadata;
import io.grpc.ServerCall;
import io.grpc.ServerCallHandler;
import io.grpc.ServerInterceptor;
import io.grpc.Status;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class GrpcExceptionHandler implements ServerInterceptor {

    @Override
    public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(ServerCall<ReqT, RespT> call, Metadata headers, ServerCallHandler<ReqT, RespT> next) {

        ServerCall<ReqT, RespT> wrappedCall = new ForwardingServerCall.SimpleForwardingServerCall<ReqT, RespT>(call) {
            @Override
            public void close(Status status, Metadata trailers) {
                if (!status.isOk()) {
                    String methodName = call.getMethodDescriptor()
                        .getFullMethodName();
                    log.error("gRPC method {} failed with status: {} - Description: {}", methodName, status.getCode(), status.getDescription());
                }
                super.close(status, trailers);
            }
        };

        return new ForwardingServerCallListener.SimpleForwardingServerCallListener<ReqT>(next.startCall(wrappedCall, headers)) {

            @Override
            public void onMessage(ReqT message) {
                try {
                    super.onMessage(message);
                } catch (Exception e) {
                    handleException(e, wrappedCall);
                }
            }

            @Override
            public void onHalfClose() {
                try {
                    super.onHalfClose();
                } catch (Exception e) {
                    handleException(e, wrappedCall);
                }
            }

            @Override
            public void onCancel() {
                log.debug("gRPC call cancelled: {}", call.getMethodDescriptor()
                    .getFullMethodName());
                super.onCancel();
            }

            @Override
            public void onComplete() {
                log.debug("gRPC call completed: {}", call.getMethodDescriptor()
                    .getFullMethodName());
                super.onComplete();
            }
        };
    }

    private <ReqT, RespT> void handleException(Exception e, ServerCall<ReqT, RespT> call) {
        String methodName = call.getMethodDescriptor()
            .getFullMethodName();
        log.error("Exception in gRPC service method {}: ", methodName, e);

        Status status = mapExceptionToStatus(e);
        Metadata trailers = new Metadata();

        trailers.put(Metadata.Key.of("correlation-id", Metadata.ASCII_STRING_MARSHALLER), generateCorrelationId());

        call.close(status, trailers);
    }

    private Status mapExceptionToStatus(Exception e) {
        Throwable cause = e;
        if (e instanceof CompletionException && e.getCause() != null) {
            cause = e.getCause();
        }

        if (cause instanceof IllegalArgumentException) {
            return Status.INVALID_ARGUMENT.withDescription(sanitizeErrorMessage(cause.getMessage()))
                .withCause(cause);

        } else if (cause instanceof AccessDeniedException || cause instanceof SecurityException) {
            return Status.PERMISSION_DENIED.withDescription("Access denied")
                .withCause(cause);

        } else if (cause instanceof ConstraintViolationException) {
            return Status.INVALID_ARGUMENT.withDescription("Validation failed: " + sanitizeErrorMessage(cause.getMessage()))
                .withCause(cause);

        } else if (cause instanceof DataAccessException) {
            return Status.INTERNAL.withDescription("Database error occurred")
                .withCause(cause);

        } else if (cause instanceof NullPointerException) {
            return Status.INTERNAL.withDescription("Required field is missing")
                .withCause(cause);

        } else if (isResourceNotFoundException(cause)) {
            return Status.NOT_FOUND.withDescription("Resource not found")
                .withCause(cause);

        } else if (isTimeoutException(cause)) {
            return Status.DEADLINE_EXCEEDED.withDescription("Operation timed out")
                .withCause(cause);

        } else if (isUnavailableException(cause)) {
            return Status.UNAVAILABLE.withDescription("Service temporarily unavailable")
                .withCause(cause);

        } else {
            return Status.INTERNAL.withDescription("An internal error occurred")
                .withCause(cause);
        }
    }

    private boolean isResourceNotFoundException(Throwable cause) {
        String className = cause.getClass()
            .getSimpleName()
            .toLowerCase();
        String message = cause.getMessage() != null ? cause.getMessage()
            .toLowerCase() : "";

        return className.contains("notfound") || className.contains("entitynotfound") || message.contains("not found") || message.contains("does not exist");
    }

    private boolean isTimeoutException(Throwable cause) {
        return cause.getClass()
            .getSimpleName()
            .toLowerCase()
            .contains("timeout") || cause instanceof java.util.concurrent.TimeoutException;
    }

    private boolean isUnavailableException(Throwable cause) {
        String className = cause.getClass()
            .getSimpleName()
            .toLowerCase();
        return className.contains("unavailable") || className.contains("circuit") || className.contains("connection");
    }

    private String sanitizeErrorMessage(String message) {
        if (message == null) {
            return "No additional information available";
        }

        return message.replaceAll("(?i)password[=:]\\s*\\S+", "password=***")
            .replaceAll("(?i)token[=:]\\s*\\S+", "token=***")
            .replaceAll("(?i)secret[=:]\\s*\\S+", "secret=***")
            .trim();
    }

    private String generateCorrelationId() {
        return "grpc-" + System.currentTimeMillis() + "-" + (int) (Math.random() * 1000);
    }
}