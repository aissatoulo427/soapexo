package com.example.soapserver.dto;

/**
 * On sépare volontairement ce DTO de l'entité JPA (TypeProduit) : c'est ce DTO,
 * pas l'entité, qui apparaît dans le WSDL. Bonne pratique : ne jamais
 * exposer directement les entités JPA sur le fil (proxies Hibernate,
 * relations lazy, etc. posent problème avec JAXB).
 *
 * IMPORTANT pour JAXB/CXF : garder un constructeur public sans argument.
 */
public class TypeProduitDTO {

    private Long id;
    private String libelle;

    public TypeProduitDTO() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }
}
