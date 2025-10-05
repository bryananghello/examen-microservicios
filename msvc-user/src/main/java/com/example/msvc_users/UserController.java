package com.example.msvc_users;

import com.example.msvc_users.UserController;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.Date;
import java.util.List;

@RestController
public class UserController {

    @Value("${server.port}")
    private int port;

    @GetMapping("/users")
    public List<User> listarUsuarios() {
        return Arrays.asList(
                new User(1L, "12345678", "Cesar", "Santos", new Date(), port),
                new User(2L, "87654321", "Maria", "Lopez", new Date(), port),
                new User(3L, "11223344", "Juan", "Perez", new Date(), port)
        );
    }
}