package com.devgu.api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devgu.api.entity.ClienteEntity;
import com.devgu.api.repository.ClienteRepository;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    @Autowired
    private ClienteRepository clienteRepository;

    @PostMapping
    public ClienteEntity criar(@RequestBody ClienteEntity cliente) {
        return clienteRepository.save(cliente);
    }

    @GetMapping()
    public List<ClienteEntity> listarClientes() {
        return clienteRepository.findAll();
    }

}