package com.example.msvc_client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "msvc-users")
public interface UserClient {
    @GetMapping("/users")
    List<User> getUsers();
}