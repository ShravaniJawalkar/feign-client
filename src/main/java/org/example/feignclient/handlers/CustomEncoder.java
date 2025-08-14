package org.example.feignclient.handlers;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import feign.RequestTemplate;
import feign.codec.EncodeException;
import feign.codec.Encoder;

import java.lang.reflect.Type;

public class CustomEncoder implements Encoder {
    @Override
    public void encode(Object o, Type type, RequestTemplate requestTemplate) throws EncodeException {
        ObjectMapper mapper = new ObjectMapper();
        try {
            String s =mapper.writeValueAsString(o);
            requestTemplate.body(s);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }
}
