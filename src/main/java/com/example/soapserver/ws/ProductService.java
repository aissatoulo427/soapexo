package com.example.soapserver.ws;

import com.example.soapserver.dto.ProductDTO;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;

import java.util.List;

/**
 * C'est ce contrat que CXF transforme en WSDL, visible à l'URL :
 * http://localhost:8080/services/products?wsdl
 */
@WebService
public interface ProductService {

    @WebMethod
    ProductDTO createProduct(@WebParam(name = "product") ProductDTO product);

    @WebMethod
    ProductDTO getProduct(@WebParam(name = "id") Long id);

    @WebMethod
    List<ProductDTO> getAllProducts();

    @WebMethod
    ProductDTO updateProduct(@WebParam(name = "product") ProductDTO product);

    @WebMethod
    boolean deleteProduct(@WebParam(name = "id") Long id);
}
