package com.cairone.ms.gateway.filters.factories;

import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.OrderedGatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.ResponseCookie;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Optional;

@Slf4j
@Component
public class SampleCookieGatewayFilterFactory extends AbstractGatewayFilterFactory<SampleCookieGatewayFilterFactory.Config> {

    public SampleCookieGatewayFilterFactory() {
        super(Config.class);
    }

    @Override
    public List<String> shortcutFieldOrder() {
        // The order of the fields in the configuration class determines the order of the arguments in the filter
        return List.of("message", "name", "value");
    }

    @Override
    public GatewayFilter apply(Config config) {
        return new OrderedGatewayFilter(
                (exchange, chain) -> {

                    // Before request processing
                    log.info("SampleCookieGatewayFilterFactory - PRE filter message: {}", config.getMessage());

                    return chain.filter(exchange).then(Mono.fromRunnable(() -> {
                        // After request processing
                        Optional.ofNullable(config.value).ifPresent(cookie ->
                            exchange.getResponse().addCookie(ResponseCookie.from(config.name, cookie).build())
                        );
                        log.info("SampleCookieGatewayFilterFactory - POST filter message: {}", config.getMessage());
                    }));
        },
        100);
    }

    @Data
    public static class Config {

        private String name;
        private String value;
        private String message;
    }
}
