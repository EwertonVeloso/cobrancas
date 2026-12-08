package com.dac.chargemanager.api.dto;

public record ClienteResponse(
        Long id,
        String nome,
        String email,
        String cpf) {
}
