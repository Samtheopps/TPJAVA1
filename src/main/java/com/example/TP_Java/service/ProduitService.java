package com.example.TP_Java.service;

import com.example.TP_Java.model.Produit;
import com.example.TP_Java.repository.ProduitRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProduitService {

    private final ProduitRepository produitRepository;

    public List<Produit> getAllProduits() {
        return produitRepository.findAll();
    }

    public Produit saveProduit(Produit produit) {
        return produitRepository.save(produit);
    }

    public Optional<Produit> getProduitById(Integer id) {
        return produitRepository.findById(id);
    }

    public void deleteProduit(Integer id) {
        produitRepository.deleteById(id);
    }

    public List<Produit> rechercherProduits(String nom, String typeThe, String tri) {
        List<Produit> produits;

        boolean hasNom = nom != null && !nom.trim().isEmpty();
        boolean hasType = typeThe != null && !typeThe.trim().isEmpty();

        if (hasNom && hasType) {
            produits = produitRepository.findByNomContainingIgnoreCaseAndTypeThe(nom, typeThe);
        } else if (hasNom) {
            produits = produitRepository.findByNomContainingIgnoreCase(nom);
        } else if (hasType) {
            produits = produitRepository.findByTypeThe(typeThe);
        } else {
            produits = getProduitsTriés(tri);
        }

        return produits;
    }

    private List<Produit> getProduitsTriés(String tri) {
        if (tri == null) return produitRepository.findAll();

        return switch (tri) {
            case "nom_asc" -> produitRepository.findAllByOrderByNomAsc();
            case "nom_desc" -> produitRepository.findAllByOrderByNomDesc();
            case "prix_asc" -> produitRepository.findAllByOrderByPrixAsc();
            case "prix_desc" -> produitRepository.findAllByOrderByPrixDesc();
            case "quantite_asc" -> produitRepository.findAllByOrderByQuantiteStockAsc();
            case "quantite_desc" -> produitRepository.findAllByOrderByQuantiteStockDesc();
            default -> produitRepository.findAll();
        };
    }
}
