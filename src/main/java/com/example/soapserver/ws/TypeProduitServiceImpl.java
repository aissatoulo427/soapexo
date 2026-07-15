package com.example.soapserver.ws;

import com.example.soapserver.dto.TypeProduitDTO;
import com.example.soapserver.entity.TypeProduit;
import com.example.soapserver.repository.TypeProduitRepository;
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
@WebService(endpointInterface = "com.example.soapserver.ws.TypeProduitService")
public class TypeProduitServiceImpl implements TypeProduitService {

    private final TypeProduitRepository repository;

    public TypeProduitServiceImpl(TypeProduitRepository repository) {
        this.repository = repository;
    }

    @Override
    public TypeProduitDTO createTypeProduit(TypeProduitDTO dto) {
        TypeProduit typeProduit = toEntity(dto);
        typeProduit.setId(null); // sécurité : un create ne doit jamais réutiliser un id existant
        TypeProduit saved = repository.save(typeProduit);
        return toDTO(saved);
    }

    @Override
    public TypeProduitDTO getTypeProduit(Long id) {
        return repository.findById(id)
                .map(this::toDTO)
                .orElse(null);
    }

    @Override
    public List<TypeProduitDTO> getAllTypeProduits() {
        return repository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public TypeProduitDTO updateTypeProduit(TypeProduitDTO dto) {
        if (dto.getId() == null || !repository.existsById(dto.getId())) {
            return null;
        }
        TypeProduit saved = repository.save(toEntity(dto));
        return toDTO(saved);
    }

    @Override
    public boolean deleteTypeProduit(Long id) {
        if (!repository.existsById(id)) {
            return false;
        }
        repository.deleteById(id);
        return true;
    }

    private TypeProduitDTO toDTO(TypeProduit t) {
        TypeProduitDTO dto = new TypeProduitDTO();
        dto.setId(t.getId());
        dto.setLibelle(t.getLibelle());
        return dto;
    }

    private TypeProduit toEntity(TypeProduitDTO dto) {
        TypeProduit t = new TypeProduit();
        t.setId(dto.getId());
        t.setLibelle(dto.getLibelle());
        return t;
    }
}
