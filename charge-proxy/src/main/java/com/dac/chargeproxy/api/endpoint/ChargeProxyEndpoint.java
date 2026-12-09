package com.dac.chargeproxy.api.endpoint;

import com.dac.chargeproxy.api.dto.StatusResponse;
import jakarta.jws.WebMethod;
import jakarta.jws.WebResult;
import jakarta.jws.WebService;

@WebService(name = "ChargeProxy", targetNamespace = ChargeProxyEndpoint.NAMESPACE)
public interface ChargeProxyEndpoint {

    String NAMESPACE = "http://chargeproxy.dac.com/";

    @WebMethod(operationName = "verificarStatus")
    @WebResult(name = "status")
    StatusResponse verificarStatus();
}
