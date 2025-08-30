package com.ecommerce.auth.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Map;

@FeignClient(name = "user-service", url = "http://localhost:8082")
public interface UserClient {

    @PostMapping("/api/users/internal")
    void createUser(@RequestBody Map<String, String> body);
}
