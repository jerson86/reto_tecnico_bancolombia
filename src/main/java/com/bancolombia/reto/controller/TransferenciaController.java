package com.bancolombia.reto.controller;

import com.bancolombia.reto.service.TransferenciaService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;

import static io.netty.handler.codec.http.HttpHeaderValues.APPLICATION_JSON;
import static org.springframework.web.reactive.function.server.RequestPredicates.*;

@Configuration
public class TransferenciaController {
    @Bean
    public RouterFunction<ServerResponse> route(TransferenciaService handler) {
        return RouterFunctions
                .route(GET("/api/transfer").and(accept(APPLICATION_JSON)), handler::getAll)
                .andRoute(POST("/api/transfer/{id}"), handler::post);
    }
}
