package com.dac.chargemanager.business.model;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Getter
@AllArgsConstructor
@EqualsAndHashCode
@ToString
public class Cliente {

    private final Long id;
    private final String nome;
    private final String email;
    private final String cpf;
}
