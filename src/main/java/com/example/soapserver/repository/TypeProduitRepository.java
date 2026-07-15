package com.example.soapserver.repository;

import com.example.soapserver.entity.TypeProduit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TypeProduitRepository extends JpaRepository<TypeProduit, Long> {
}
