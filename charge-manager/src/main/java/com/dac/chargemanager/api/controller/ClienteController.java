package com.dac.chargemanager.api.controller;

import com.dac.chargemanager.api.dto.ClienteResponse;
import com.dac.chargemanager.api.dto.CriarClienteRequest;
import com.dac.chargemanager.api.mapper.ClienteMapper;
import com.dac.chargemanager.business.model.Cliente;
import com.dac.chargemanager.business.service.ClienteService;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/clientes")
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteService clienteService;

    @PostMapping
    public ResponseEntity<ClienteResponse> criar(@RequestBody CriarClienteRequest request) {
        Cliente cliente = clienteService.criarCliente(
                request.nome(),
                request.email(),
                request.cpf());
        return ResponseEntity.status(HttpStatus.CREATED).body(ClienteMapper.from(cliente));
    }

    @GetMapping
    public ResponseEntity<List<ClienteResponse>> listar() {
        List<ClienteResponse> clientes = clienteService.listarClientes()
                .stream()
                .map(ClienteMapper::from)
                .toList();
        return ResponseEntity.ok(clientes);
    }

}
