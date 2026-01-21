package com.example.TP_Java.controller;

import com.example.TP_Java.model.Produit;
import com.example.TP_Java.service.ProduitService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/produits")
@RequiredArgsConstructor
public class ProduitController {

    private final ProduitService produitService;

    @GetMapping("/")
    public String listeProduits(
            @RequestParam(required = false) String nom,
            @RequestParam(required = false) String typeThe,
            @RequestParam(required = false) String tri,
            Model model) {

        model.addAttribute("produits", produitService.rechercherProduits(nom, typeThe, tri));
        model.addAttribute("nomRecherche", nom);
        model.addAttribute("typeRecherche", typeThe);
        model.addAttribute("triActuel", tri);
        return "index";
    }

    @GetMapping("/nouveau")
    public String afficherFormulaire(Model model) {
        model.addAttribute("produit", new Produit());
        return "formulaire-produit";
    }

    @PostMapping("/enregistrer")
    public String enregistrerProduit(@ModelAttribute Produit produit) {
        produitService.saveProduit(produit);
        return "redirect:/produits/";
    }

    @GetMapping("/modifier/{id}")
    public String afficherFormulaireModification(@PathVariable Integer id, Model model) {
        produitService.getProduitById(id).ifPresent(produit -> model.addAttribute("produit", produit));
        return "formulaire-produit";
    }

    @PostMapping("/modifier/{id}")
    public String modifierProduit(@PathVariable Integer id, @ModelAttribute Produit produit) {
        produit.setId(id);
        produitService.saveProduit(produit);
        return "redirect:/produits/";
    }

    @GetMapping("/supprimer/{id}")
    public String supprimerProduit(@PathVariable Integer id) {
        produitService.deleteProduit(id);
        return "redirect:/produits/";
    }
}