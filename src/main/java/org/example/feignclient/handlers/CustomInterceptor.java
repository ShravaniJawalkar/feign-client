package org.example.feignclient.handlers;

import feign.RequestInterceptor;
import feign.RequestTemplate;

public class CustomInterceptor implements RequestInterceptor {
    @Override
    public void apply(RequestTemplate requestTemplate) {
        requestTemplate.header("X-Custom-Header", "value");
        requestTemplate.query("customQueryParam", "customValue");
    }
}
