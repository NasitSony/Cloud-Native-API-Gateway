package com.veriprotocol.gateway_service.filter;


import java.util.Optional;
import java.util.UUID;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.http.HttpHeaders;

//import ch.qos.logback.core.util.Duration;
import java.time.Duration;
import reactor.core.publisher.Mono;

@Component
public class RequestIdFilter implements GlobalFilter, Ordered{
	
	  private static final Logger log = LoggerFactory.getLogger(RequestIdFilter.class);
	  private static final String HEADER = "X-Request-Id";


	@Override
	public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
		// TODO Auto-generated method stub
		long startNanos = System.nanoTime();

	    //String requestId = exchange.getRequest().getHeaders().getFirst(HEADER);
	   // if (requestId == null || requestId.isBlank()) {
	     // requestId = UUID.randomUUID().toString();
	   // }
	    
	    String requestId = Optional.ofNullable(
	    		exchange.getRequest().getHeaders().getFirst(HEADER))
	            .filter(s -> !s.isBlank())
	            .orElse(UUID.randomUUID().toString());

	   // String method = exchange.getRequest().getMethodValue();
	    String method = String.valueOf(exchange.getRequest().getMethod());
	    String path = exchange.getRequest().getURI().getRawPath();

	    ServerWebExchange mutated = exchange.mutate()
	        .request(r -> r.headers(h -> h.set(HEADER, requestId)))
	        .build();

	    return chain.filter(mutated)
	        .doOnSuccess(v -> logResult(mutated, method, path, requestId, startNanos))
	        .doOnError(err -> logError(mutated, method, path, requestId, startNanos, err));
	}

	private void logError(ServerWebExchange ex, String method, String path, String requestId, long startNanos,
			Throwable err) {
		// TODO Auto-generated method stub
		Integer status = ex.getResponse().getStatusCode() != null ? ex.getResponse().getStatusCode().value() : null;
	    long ms = Duration.ofNanos(System.nanoTime() - startNanos).toMillis();
	    log.warn("rid={} {} {} -> status={} latencyMs={} err={}", requestId, method, path, status, ms, err.toString());
	 
	}

	private void logResult(ServerWebExchange ex, String method, String path, String requestId, long startNanos) {
		// TODO Auto-generated method stub
		Integer status = ex.getResponse().getStatusCode() != null ? ex.getResponse().getStatusCode().value() : null;
	    long ms = Duration.ofNanos(System.nanoTime() - startNanos).toMillis();
	    log.info("rid={} {} {} -> status={} latencyMs={}", requestId, method, path, status, ms);
	 
	}

	@Override
	public int getOrder() {
		// TODO Auto-generated method stub
		return -1; // run early
	}

}
