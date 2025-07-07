package io.github.venkat1701.rearclang.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.grpc.server.GlobalServerInterceptor;

import io.github.venkat1701.rearclang.infrastructure.grpc.GrpcAuthInterceptor;
import io.github.venkat1701.rearclang.infrastructure.grpc.GrpcExceptionHandler;
import io.github.venkat1701.rearclang.infrastructure.grpc.GrpcLoggingInterceptor;
import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor
public class GrpcConfig {

    private final GrpcAuthInterceptor grpcAuthInterceptor;
    private final GrpcExceptionHandler grpcExceptionHandler;

    @Bean
    @GlobalServerInterceptor
    public GrpcAuthInterceptor authInterceptor() {
        return grpcAuthInterceptor;
    }

    @Bean
    @GlobalServerInterceptor
    public GrpcExceptionHandler exceptionHandler() {
        return grpcExceptionHandler;
    }

    @Bean
    @GlobalServerInterceptor
    public GrpcLoggingInterceptor loggingInterceptor() {
        return new GrpcLoggingInterceptor();
    }
}