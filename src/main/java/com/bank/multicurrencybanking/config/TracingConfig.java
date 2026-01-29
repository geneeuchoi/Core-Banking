package com.bank.multicurrencybanking.config;

import brave.Tracing;
import brave.context.slf4j.MDCScopeDecorator;
import brave.propagation.B3Propagation;
import brave.propagation.ThreadLocalCurrentTraceContext;
import brave.sampler.Sampler;
import io.micrometer.tracing.brave.bridge.BraveBaggageManager;
import io.micrometer.tracing.brave.bridge.BraveCurrentTraceContext;
import io.micrometer.tracing.brave.bridge.BraveTracer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import zipkin2.reporter.brave.AsyncZipkinSpanHandler;
import zipkin2.reporter.urlconnection.URLConnectionSender;

/**
 * Micrometer Tracing 설정
 * Brave 기반 Tracer 빈 생성
 */
@Configuration
public class TracingConfig {

    @Bean
    public Tracing tracing() {
        // Zipkin Sender 설정
        URLConnectionSender sender = URLConnectionSender.create("http://localhost:9411/api/v2/spans");

        // Zipkin 리포터 설정
        AsyncZipkinSpanHandler zipkinSpanHandler = AsyncZipkinSpanHandler.create(sender);

        // MDC에 traceId/spanId 자동 추가
        ThreadLocalCurrentTraceContext braveCurrentTraceContext =
                ThreadLocalCurrentTraceContext.newBuilder()
                        .addScopeDecorator(MDCScopeDecorator.get())
                        .build();

        // Brave Tracing 설정
        return Tracing.newBuilder()
                .localServiceName("core-banking")
                .sampler(Sampler.ALWAYS_SAMPLE)
                .currentTraceContext(braveCurrentTraceContext)
                .propagationFactory(B3Propagation.FACTORY)
                .addSpanHandler(zipkinSpanHandler)
                .build();
    }

    @Bean
    public io.micrometer.tracing.Tracer tracer(Tracing tracing) {
        // Micrometer Tracer로 래핑
        return new BraveTracer(
                tracing.tracer(),
                new BraveCurrentTraceContext(tracing.currentTraceContext()),
                new BraveBaggageManager()
        );
    }
}
