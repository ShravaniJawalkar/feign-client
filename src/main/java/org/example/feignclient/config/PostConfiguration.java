package org.example.feignclient.config;

import feign.RequestInterceptor;
import feign.Retryer;
import feign.codec.Decoder;
import feign.codec.Encoder;
import feign.codec.ErrorDecoder;
import org.example.feignclient.handlers.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PostConfiguration {

    @Bean
    public Encoder feignEncoder() {
        return new CustomEncoder();
    }

    @Bean
    public Decoder feignDecoder() {
        return new CustomDecoder();
    }

    @Bean
    public Retryer feignRetryer() {
        // Customize the retryer as needed
       // return new Retryer.Default(100, 1000, 3); // initial interval, max interval, max attempts
        return new CustomRetryer();
    }

    @Bean
    public ErrorDecoder feignErrorDecoder() {
        // Customize the error decoder as needed
        return new CustomErrorDecoder(); // or your custom error decoder
    }

    @Bean
    public RequestInterceptor requestInterceptor() {
        return new CustomInterceptor();
    }

}
