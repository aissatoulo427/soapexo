package com.example.soapserver.config;

import com.example.soapserver.ws.ProductServiceImpl;
import com.example.soapserver.ws.TypeProduitServiceImpl;
import jakarta.xml.ws.Endpoint;
import org.apache.cxf.Bus;
import org.apache.cxf.jaxws.EndpointImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CxfConfig {

    @Autowired
    private Bus bus;

    // Spring injecte ici le bean ProductServiceImpl déjà construit,
    // avec son ProductRepository déjà branché.
    @Autowired
    private ProductServiceImpl productServiceImpl;

    @Autowired
    private TypeProduitServiceImpl typeProduitServiceImpl;

    @Bean
    public Endpoint productEndpoint() {
        EndpointImpl endpoint = new EndpointImpl(bus, productServiceImpl);
        endpoint.publish("/products");
        return endpoint;
    }

    @Bean
    public Endpoint typeProduitEndpoint() {
        EndpointImpl endpoint = new EndpointImpl(bus, typeProduitServiceImpl);
        endpoint.publish("/typeproduits");
        return endpoint;
    }
}
