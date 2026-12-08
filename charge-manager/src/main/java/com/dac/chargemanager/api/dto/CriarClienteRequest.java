package com.dac.chargemanager.api.dto;

public record CriarClienteRequest(
        String nome,
        String email,
        String cpf
) {
}
