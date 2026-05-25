package com.example.demo.service;

import com.example.demo.model.Cliente;
import com.example.demo.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository repository;

    public Cliente salvar(Cliente cliente) {
        return repository.save(cliente);
    }

    public List<Cliente> listarTodos() {
        return repository.findAll();
    }

    public Optional<Cliente> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public Cliente atualizar(Long id, Cliente dadosNovos) {
        Cliente cliente = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
        cliente.setNome(dadosNovos.getNome());
        cliente.setCnpj(dadosNovos.getCnpj());
        cliente.setEndereco(dadosNovos.getEndereco());
        cliente.setTelefone(dadosNovos.getTelefone());
        cliente.setEmail(dadosNovos.getEmail());
        cliente.setFormapagto(dadosNovos.getFormapagto());
        cliente.setStatus(dadosNovos.getStatus());
        return repository.save(cliente);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}