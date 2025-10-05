package com.example.msvc_client;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

@Service
public class ClientService {

    private final UserClient userClient;
    private final Random random = new Random();

    public ClientService(UserClient userClient) {
        this.userClient = userClient;
    }

    public List<Client> listarClientes() {
        return userClient.getUsers().stream().map(user -> {
            Client c = new Client();
            c.setId(user.getId());
            c.setDni(user.getDni());
            c.setNombres(user.getNombres());
            c.setApellidos(user.getApellidos());
            c.setUsuario(generarUsuario(user.getNombres(), user.getApellidos()));
            c.setContrasenia(generarContrasenia());
            c.setPort(user.getPort());
            return c;
        }).collect(Collectors.toList());
    }

    private String generarUsuario(String nombres, String apellidos) {
        return nombres.toLowerCase() + "." + apellidos.toLowerCase();
    }

    private String generarContrasenia() {
        return "P@" + (1000 + random.nextInt(9000));
    }
}