package com.devgu.api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devgu.api.entity.ClienteEntity;
import com.devgu.api.repository.ClienteRepository;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;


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

       @PutMapping("/{id}")
    public ClienteEntity atualizar(@PathVariable Long id, @RequestBody ClienteEntity cliente) {
        cliente.setId(id);
        return clienteRepository.save(cliente);
    }

    @DeleteMapping("/{id}")
     public void deletar(@PathVariable Long id){
        clienteRepository.deleteById(id);
     }

}