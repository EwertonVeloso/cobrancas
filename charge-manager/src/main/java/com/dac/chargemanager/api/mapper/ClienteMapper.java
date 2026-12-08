package com.dac.chargemanager.api.mapper;

import com.dac.chargemanager.api.dto.ClienteResponse;
import com.dac.chargemanager.business.model.Cliente;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class ClienteMapper {

    public static ClienteResponse from(Cliente cliente) {
        return new ClienteResponse(
                cliente.getId(),
                cliente.getNome(),
                cliente.getEmail(),
                cliente.getCpf());
    }
}
