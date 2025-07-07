package io.github.venkat1701.rearclang.infrastructure.grpc;

import java.net.SocketAddress;
import java.util.concurrent.atomic.AtomicLong;

import io.grpc.ForwardingServerCall;
import io.grpc.ForwardingServerCallListener;
import io.grpc.Grpc;
import io.grpc.Metadata;
import io.grpc.ServerCall;
import io.grpc.ServerCallHandler;
import io.grpc.ServerInterceptor;
import io.grpc.Status;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class GrpcLoggingInterceptor implements ServerInterceptor {

    private static final AtomicLong REQUEST_COUNTER = new AtomicLong(0);

    @Override
    public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(ServerCall<ReqT, RespT> call, Metadata headers, ServerCallHandler<ReqT, RespT> next) {

        String methodName = call.getMethodDescriptor()
            .getFullMethodName();
        String clientAddress = extractClientAddress(call);
        long requestId = REQUEST_COUNTER.incrementAndGet();
        long startTime = System.currentTimeMillis();

        log.info("gRPC Request [{}] Started: {} from {}", requestId, methodName, clientAddress);

        if (log.isDebugEnabled()) {
            logHeaders(headers, requestId, "Request");
        }

        ServerCall<ReqT, RespT> wrappedCall = new ForwardingServerCall.SimpleForwardingServerCall<ReqT, RespT>(call) {
            @Override
            public void sendMessage(RespT message) {
                if (log.isTraceEnabled()) {
                    log.trace("gRPC Request [{}] Sending response: {}", requestId, sanitizeMessage(message.toString()));
                }
                super.sendMessage(message);
            }

            @Override
            public void close(Status status, Metadata trailers) {
                long duration = System.currentTimeMillis() - startTime;

                if (status.isOk()) {
                    log.info("gRPC Request [{}] Completed: {} - Duration: {}ms - Status: OK", requestId, methodName, duration);
                } else {
                    log.warn("gRPC Request [{}] Failed: {} - Duration: {}ms - Status: {} - Description: {}", requestId, methodName, duration, status.getCode(),
                        sanitizeErrorMessage(status.getDescription()));
                }

                if (log.isDebugEnabled() && trailers.keys()
                    .size() > 0) {
                    logHeaders(trailers, requestId, "Response");
                }

                super.close(status, trailers);
            }
        };

        return new ForwardingServerCallListener.SimpleForwardingServerCallListener<ReqT>(next.startCall(wrappedCall, headers)) {

            @Override
            public void onMessage(ReqT message) {
                if (log.isTraceEnabled()) {
                    log.trace("gRPC Request [{}] Received message: {}", requestId, sanitizeMessage(message.toString()));
                }
                super.onMessage(message);
            }

            @Override
            public void onHalfClose() {
                log.debug("gRPC Request [{}] Half close received", requestId);
                super.onHalfClose();
            }

            @Override
            public void onCancel() {
                long duration = System.currentTimeMillis() - startTime;
                log.warn("gRPC Request [{}] Cancelled: {} - Duration: {}ms", requestId, methodName, duration);
                super.onCancel();
            }

            @Override
            public void onComplete() {
                log.debug("gRPC Request [{}] Complete", requestId);
                super.onComplete();
            }
        };
    }

    private String extractClientAddress(ServerCall<?, ?> call) {
        try {
            SocketAddress remoteAddress = call.getAttributes()
                .get(Grpc.TRANSPORT_ATTR_REMOTE_ADDR);
            return remoteAddress != null ? remoteAddress.toString() : "unknown";
        } catch (Exception e) {
            return "unknown";
        }
    }

    private void logHeaders(Metadata headers, long requestId, String type) {
        try {
            for (String key : headers.keys()) {
                if (isSensitiveHeader(key)) {
                    log.debug("gRPC Request [{}] {} Header: {} = ***", requestId, type, key);
                } else {
                    String value = headers.get(Metadata.Key.of(key, Metadata.ASCII_STRING_MARSHALLER));
                    log.debug("gRPC Request [{}] {} Header: {} = {}", requestId, type, key, value);
                }
            }
        } catch (Exception e) {
            log.debug("gRPC Request [{}] Error logging {} headers: {}", requestId, type, e.getMessage());
        }
    }

    private boolean isSensitiveHeader(String headerKey) {
        String key = headerKey.toLowerCase();
        return key.contains("authorization") || key.contains("token") || key.contains("password") || key.contains("secret") || key.contains("api-key");
    }

    private String sanitizeMessage(String message) {
        if (message == null) {
            return "null";
        }
        if (message.length() > 500) {
            message = message.substring(0, 500) + "... (truncated)";
        }
        return message.replaceAll("(?i)password[=:]\\s*\"[^\"]*\"", "password=\"***\"")
            .replaceAll("(?i)token[=:]\\s*\"[^\"]*\"", "token=\"***\"")
            .replaceAll("(?i)secret[=:]\\s*\"[^\"]*\"", "secret=\"***\"");
    }

    private String sanitizeErrorMessage(String description) {
        if (description == null) {
            return "No description";
        }
        return sanitizeMessage(description);
    }
}