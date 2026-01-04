package com.example.gestion_commandes.controller;

import com.example.gestion_commandes.DAO.ProduitDAO;
import com.example.gestion_commandes.model.Produit;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/produits")
public class ProduitController {

    private final ProduitDAO produitDAO;

    public ProduitController(ProduitDAO produitDAO) {
        this.produitDAO = produitDAO;
    }

    //  LIST
    @GetMapping
    public String list(Model model) {
        model.addAttribute("produits", produitDAO.findAll());
        return "produits";
    }

    //  ADD
    @PostMapping("/add")
    public String add(
            @RequestParam String nom,
            @RequestParam String descr,
            @RequestParam double prix,
            @RequestParam int quantite,
            @RequestParam MultipartFile image
    ) throws Exception {

        Produit p = new Produit();
        p.setNom(nom);
        p.setDescr(descr);
        p.setPrix(prix);
        p.setQuantite(quantite);
        p.setImage(image.getBytes());

        produitDAO.save(p);
        return "redirect:/produits";
    }

    //  UPDATE
    @PostMapping("/update")
    public String update(
            @RequestParam Long id,
            @RequestParam String nom,
            @RequestParam String descr,
            @RequestParam double prix,
            @RequestParam int quantite,
            @RequestParam(required = false) MultipartFile image
    ) throws Exception {

        Produit p = produitDAO.findById(id);
        p.setNom(nom);
        p.setDescr(descr);
        p.setPrix(prix);
        p.setQuantite(quantite);

        if (image != null && !image.isEmpty()) {
            p.setImage(image.getBytes());
        }

        produitDAO.update(p);
        return "redirect:/produits";
    }

    //  DELETE
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        produitDAO.delete(id);
        return "redirect:/produits";
    }

    //  IMAGE
    @GetMapping("/image/{id}")
    @ResponseBody
    public byte[] image(@PathVariable Long id) {
        return produitDAO.findById(id).getImage();
    }
}
