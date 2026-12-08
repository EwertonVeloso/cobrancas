package com.dac.chargemanager.business.service;

import com.dac.chargemanager.business.model.Cliente;
import com.dac.chargemanager.infra.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public Cliente criarCliente(String nome, String email, String cpf) {
        validarCampoObrigatorio(nome, "nome");
        validarCampoObrigatorio(email, "email");
        validarCampoObrigatorio(cpf, "cpf");

        Cliente novoCliente = new Cliente(null, nome.trim(), email.trim(), cpf.trim());
        return clienteRepository.salvar(novoCliente);
    }

    public List<Cliente> listarClientes() {
        return clienteRepository.listarTodos();
    }

    private void validarCampoObrigatorio(String valor, String campo) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("O campo '" + campo + "' e obrigatorio.");
        }
    }
}
