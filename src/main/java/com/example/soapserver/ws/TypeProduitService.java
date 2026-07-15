package com.example.soapserver.ws;

import com.example.soapserver.dto.TypeProduitDTO;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;

import java.util.List;

/**
 * C'est ce contrat que CXF transforme en WSDL, visible à l'URL :
 * http://localhost:8080/services/typeproduits?wsdl
 */
@WebService
public interface TypeProduitService {

    @WebMethod
    TypeProduitDTO createTypeProduit(@WebParam(name = "typeProduit") TypeProduitDTO typeProduit);

    @WebMethod
    TypeProduitDTO getTypeProduit(@WebParam(name = "id") Long id);

    @WebMethod
    List<TypeProduitDTO> getAllTypeProduits();

    @WebMethod
    TypeProduitDTO updateTypeProduit(@WebParam(name = "typeProduit") TypeProduitDTO typeProduit);

    @WebMethod
    boolean deleteTypeProduit(@WebParam(name = "id") Long id);
}
