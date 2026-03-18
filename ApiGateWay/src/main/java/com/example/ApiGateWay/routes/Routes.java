package com.example.ApiGateWay.routes;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;

@Configuration
public class Routes {

    @Bean
    public RouteLocator gatewayRoutes(RouteLocatorBuilder builder) {
        return builder.routes()
                // MicroService1 route with circuit breaker: /microservice1/course-info -> :8583/course-info
                .route("MicroService1", r -> r
                        .path("/microservice1/**")
                        .filters(f -> f
                                .rewritePath("/microservice1/(?<segment>.*)", "/${segment}")
                                .circuitBreaker(c -> c
                                        .setName("microservice1CircuitBreaker")
                                        .setFallbackUri("forward:/fallbackRoute")))
                        .uri("http://localhost:8583"))
                // MicroService2 route: /microservice2/course-details -> :8484/course-details
                .route("MicroService2", r -> r
                        .path("/microservice2/**")
                        .filters(f -> f
                                .rewritePath("/microservice2/(?<segment>.*)", "/${segment}"))
                        .uri("http://localhost:8484"))
                .build();
    }

    @Bean
    public RouterFunction<ServerResponse> fallbackRoute() {
        return RouterFunctions.route()
                .GET("/fallbackRoute", request -> ServerResponse
                        .status(HttpStatus.SERVICE_UNAVAILABLE)
                        .bodyValue("Service Currently Unavailable, Try again after some time"))
                .build();
    }
}
