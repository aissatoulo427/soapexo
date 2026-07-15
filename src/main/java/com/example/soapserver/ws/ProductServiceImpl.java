package com.example.soapserver.ws;

import com.example.soapserver.dto.ProductDTO;
import com.example.soapserver.entity.Product;
import com.example.soapserver.repository.ProductRepository;
import jakarta.jws.WebService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * @Service : c'est Spring qui construit cet objet et lui injecte le
 * repository (constructeur ci-dessous). CXF ne fait qu'utiliser ce bean
 * déjà construit par Spring comme "implementor" de l'endpoint SOAP
 * (voir CxfConfig). C'est ce qui permet à un service SOAP d'accéder
 * normalement à la base de données via Spring Data JPA.
 */
@Service
@WebService(endpointInterface = "com.example.soapserver.ws.ProductService")
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repository;

    public ProductServiceImpl(ProductRepository repository) {
        this.repository = repository;
    }

    @Override
    public ProductDTO createProduct(ProductDTO dto) {
        Product product = toEntity(dto);
        product.setId(null); // sécurité : un create ne doit jamais réutiliser un id existant
        Product saved = repository.save(product);
        return toDTO(saved);
    }

    @Override
    public ProductDTO getProduct(Long id) {
        return repository.findById(id)
                .map(this::toDTO)
                .orElse(null);
    }

    @Override
    public List<ProductDTO> getAllProducts() {
        return repository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ProductDTO updateProduct(ProductDTO dto) {
        if (dto.getId() == null || !repository.existsById(dto.getId())) {
            return null;
        }
        Product saved = repository.save(toEntity(dto));
        return toDTO(saved);
    }

    @Override
    public boolean deleteProduct(Long id) {
        if (!repository.existsById(id)) {
            return false;
        }
        repository.deleteById(id);
        return true;
    }

    private ProductDTO toDTO(Product p) {
        ProductDTO dto = new ProductDTO();
        dto.setId(p.getId());
        dto.setNom(p.getNom());
        dto.setPrix(p.getPrix());
        dto.setQuantite(p.getQuantite());
        return dto;
    }

    private Product toEntity(ProductDTO dto) {
        Product p = new Product();
        p.setId(dto.getId());
        p.setNom(dto.getNom());
        p.setPrix(dto.getPrix());
        p.setQuantite(dto.getQuantite());
        return p;
    }
}
