package com.ermsystem.erm.LIS_RIS.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.web.client.RestTemplate;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.List;
import java.util.ArrayList;

@Configuration
public class AppConfig {
    @Value("${pacs.username:}")
    private String pacsUser;
    @Value("${pacs.password:}")
    private String pacsPass;

    @Bean
    public RestTemplate restTemplate() {
        RestTemplate r = new RestTemplate();
        if (pacsUser != null && !pacsUser.isEmpty()) {
            String auth = pacsUser + ":" + pacsPass;
            String encoded = Base64.getEncoder().encodeToString(auth.getBytes(StandardCharsets.UTF_8));
            ClientHttpRequestInterceptor interceptor = (req, body, exec) -> {
                req.getHeaders().add("Authorization", "Basic " + encoded);
                return exec.execute(req, body);
            };
            List<ClientHttpRequestInterceptor> interceptors = new ArrayList<>(r.getInterceptors());
            interceptors.add(interceptor);
            r.setInterceptors(interceptors);
        }
        return r;
    }
}
