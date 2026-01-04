package com.example.gestion_commandes.controller;

import com.example.gestion_commandes.DAO.CommandeDAO;
import com.example.gestion_commandes.DAO.ProduitDAO;
import com.example.gestion_commandes.model.Produit;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@Controller
@RequestMapping("/commande")
@Transactional
public class CommandeController {

    private final CommandeDAO commandeDAO;
    private final ProduitDAO produitDAO;

    public CommandeController(CommandeDAO commandeDAO, ProduitDAO produitDAO) {
        this.commandeDAO = commandeDAO;
        this.produitDAO = produitDAO;
    }

    // PAGE PRODUITS
    @GetMapping("/addcommande")
    public String addCommandePage(
            @RequestParam(required = false) String success,
            @RequestParam(required = false) String error,
            Model model) {

        model.addAttribute("produits", produitDAO.findAll());
        model.addAttribute("successMessage", success);
        model.addAttribute("errorMessage", error);

        return "addcommande";
    }

    // IMAGE
    @GetMapping("/image/{id}")
    @ResponseBody
    public byte[] image(@PathVariable Long id) {
        Produit p = produitDAO.findById(id);
        return p != null ? p.getImage() : new byte[0];
    }

    // AJOUT COMMANDE
    @PostMapping("/add")
    public String commander(
            @RequestParam(required = false) Long produitId,
            @RequestParam(required = false) Integer quantite) {

        // DEBUG (IMPORTANT)
        System.out.println("produitId = " + produitId);
        System.out.println("quantite = " + quantite);

        if (produitId == null || quantite == null) {
            return "redirect:/commande/addcommande?error=Paramètres manquants";
        }

        if (quantite <= 0) {
            return "redirect:/commande/addcommande?error=Quantité invalide";
        }

        Produit produit = produitDAO.findById(produitId);

        if (produit == null) {
            return "redirect:/commande/addcommande?error=Produit introuvable";
        }

        if (produit.getQuantite() < quantite) {
            return "redirect:/commande/addcommande?error=Stock insuffisant (Disponible : "
                    + produit.getQuantite() + ")";
        }

        double total = produit.getPrix() * quantite;

        commandeDAO.save(produitId, quantite, total);

        int nouveauStock = produit.getQuantite() - quantite;
        produitDAO.updateQuantite(produitId, nouveauStock);

        return "redirect:/commande/addcommande?success=Commande validée";
    }

    @GetMapping("/list")
    public String listCommandes(Model model) {

        model.addAttribute("commandes", commandeDAO.findAll());
        return "listcommandes";
    }


}

