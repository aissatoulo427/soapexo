package com.example.soapserver.dto;

/**
 * On sépare volontairement ce DTO de l'entité JPA (Product) : c'est ce DTO,
 * pas l'entité, qui apparaît dans le WSDL. Bonne pratique : ne jamais
 * exposer directement les entités JPA sur le fil (proxies Hibernate,
 * relations lazy, etc. posent problème avec JAXB).
 *
 * IMPORTANT pour JAXB/CXF : garder un constructeur public sans argument.
 */
public class ProductDTO {

    private Long id;
    private String nom;
    private Double prix;
    private Integer quantite;

    public ProductDTO() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public Double getPrix() {
        return prix;
    }

    public void setPrix(Double prix) {
        this.prix = prix;
    }

    public Integer getQuantite() {
        return quantite;
    }

    public void setQuantite(Integer quantite) {
        this.quantite = quantite;
    }
}
