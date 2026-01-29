package com.bank.multicurrencybanking.filter;

import brave.Tracing;
import brave.propagation.TraceContext;
import brave.propagation.TraceContextOrSamplingFlags;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@Slf4j
@RequiredArgsConstructor
public class TracingFilter implements Filter {

    private final Tracing tracing;

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;

        TraceContextOrSamplingFlags extracted = tracing.propagation()
                .extractor((req, key) -> ((HttpServletRequest) req).getHeader(key))
                .extract(httpRequest);

        brave.Span braveSpan;

        if (extracted.context() != null) {
            TraceContext context = extracted.context();
            log.info("Extracted B3 context: traceId={}, spanId={}",
                    context.traceIdString(), context.spanIdString());

            braveSpan = tracing.tracer().nextSpan(extracted)
                    .name("http." + httpRequest.getMethod())
                    .tag("http.method", httpRequest.getMethod())
                    .tag("http.path", httpRequest.getRequestURI())
                    .start();
        } else {
            log.warn("No B3 context found, creating new span");
            braveSpan = tracing.tracer().nextSpan()
                    .name("http." + httpRequest.getMethod())
                    .tag("http.method", httpRequest.getMethod())
                    .tag("http.path", httpRequest.getRequestURI())
                    .start();
        }

        log.info("Current span: traceId={}, spanId={}",
                braveSpan.context().traceIdString(), braveSpan.context().spanIdString());

        try (brave.Tracer.SpanInScope ws = tracing.tracer().withSpanInScope(braveSpan)) {
            chain.doFilter(request, response);
            braveSpan.tag("http.status_code", String.valueOf(httpResponse.getStatus()));
        } catch (Exception e) {
            braveSpan.error(e);
            throw e;
        } finally {
            braveSpan.finish();
        }
    }
}
