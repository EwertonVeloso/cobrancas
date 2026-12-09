package com.dac.chargeproxy.config;

import com.dac.chargeproxy.api.endpoint.ChargeProxyEndpointImpl;
import jakarta.xml.ws.Endpoint;
import org.apache.cxf.Bus;
import org.apache.cxf.jaxws.EndpointImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class WebServiceConfig {

    @Bean
    public Endpoint chargeProxyEndpoint(Bus bus, ChargeProxyEndpointImpl implementacao) {
        EndpointImpl endpoint = new EndpointImpl(bus, implementacao);
        endpoint.publish("/charge-proxy");
        return endpoint;
    }
}
