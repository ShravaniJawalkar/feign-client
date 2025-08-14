package org.example.feignclient.handlers;

import feign.Response;
import feign.codec.ErrorDecoder;
import org.example.feignclient.exception.ForbiddenException;
import org.example.feignclient.exception.NotFoundException;

public class CustomErrorDecoder implements ErrorDecoder {
    @Override
    public Exception decode(String s, Response response) {

        if (response.status() == 404) {
            return new NotFoundException("Resource not found: " + response.request().url());
        }else if (response.status() == 403) {
            return new ForbiddenException("Access forbidden: " + response.request().url());
        }
        return new Exception("Generic error: " + response.status() + " - " + response.reason());
    }
}
