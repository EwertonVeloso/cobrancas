package com.dac.chargeproxy.api.endpoint;

import com.dac.chargeproxy.api.dto.StatusResponse;
import com.dac.chargeproxy.business.service.StatusService;
import jakarta.jws.WebService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@WebService(
        serviceName = "ChargeProxyService",
        portName = "ChargeProxyPort",
        targetNamespace = ChargeProxyEndpoint.NAMESPACE,
        endpointInterface = "com.dac.chargeproxy.api.endpoint.ChargeProxyEndpoint")
public class ChargeProxyEndpointImpl implements ChargeProxyEndpoint {

    private final StatusService statusService;

    @Override
    public StatusResponse verificarStatus() {
        return new StatusResponse(
                statusService.nomeServico(),
                statusService.situacao(),
                statusService.dataHoraAtual());
    }
}
