package com.epam.training.order.clientsecurity;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import org.springframework.stereotype.Component;

import javax.servlet.http.HttpServletRequest;


@Component
public class JwtTokenRequestInterceptor implements RequestInterceptor {

    private final HttpServletRequest request;

    public JwtTokenRequestInterceptor(HttpServletRequest request) {
        this.request = request;
    }

    @Override
    public void apply(RequestTemplate template) {
        String authHeader = request.getHeader(
                "Authorization"); // get Bearer token from incoming request
        if (authHeader != null) {
            template.header("Authorization", authHeader); // forward same token
        }
    }
}