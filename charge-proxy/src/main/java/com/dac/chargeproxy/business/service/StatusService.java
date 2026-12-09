package com.dac.chargeproxy.business.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;

@Service
public class StatusService {

    @Value("${spring.application.name}")
    private String nomeServico;

    public String nomeServico() {
        return nomeServico;
    }

    public String situacao() {
        return "ATIVO";
    }

    public String dataHoraAtual() {
        return OffsetDateTime.now().toString();
    }
}
