package com.cairone.ms.gateway.filters;

import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.ResponseCookie;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Slf4j
@Component
public class SampleGlobalFilter implements GlobalFilter, Ordered {

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        log.info("SampleGlobalFilter: Before Request URI: {}", exchange.getRequest().getURI());

        // Before the request is processed, you can modify the request or add headers
        exchange.getRequest().mutate()
                .headers(headers ->
                        headers.add("x-request-header", "request-value")
                ).build();

        // Executed after the request is processed
        return chain.filter(exchange).then(Mono.fromRunnable(() -> {
                log.info("SampleGlobalFilter: After Request URI: {}", exchange.getRequest().getURI());
                exchange.getResponse().getCookies().add(
                        "colour",
                        ResponseCookie.from("colour", "red").build()
                );
                exchange.getResponse().getHeaders().add("x-custom", "custom-value");
            }
        ));
    }

    /*
    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        return Mono.just(exchange)
                .doOnNext(ex -> logger.info("SampleGlobalFilter: Request URI: {}", ex.getRequest().getURI()))
                .flatMap(chain::filter);
    }
     */

    @Override
    public int getOrder() {
        return 100;
    }
}
