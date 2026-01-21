package com.example.TP_Java.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.TP_Java.model.Produit;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProduitRepository extends JpaRepository<Produit, Integer> {

    List<Produit> findByNomContainingIgnoreCase(String nom);

    List<Produit> findByTypeThe(String typeThe);

    List<Produit> findByNomContainingIgnoreCaseAndTypeThe(String nom, String typeThe);

    List<Produit> findAllByOrderByNomAsc();

    List<Produit> findAllByOrderByNomDesc();

    List<Produit> findAllByOrderByPrixAsc();

    List<Produit> findAllByOrderByPrixDesc();

    List<Produit> findAllByOrderByQuantiteStockAsc();

    List<Produit> findAllByOrderByQuantiteStockDesc();
}
