package com.example.gestion_commandes.DAO;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository

public class CommandeProduitDAO {
    private final JdbcTemplate jdbcTemplate;

    public CommandeProduitDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void addProduitToCommande(Long commandeId, Long produitId) {
        jdbcTemplate.update(
                "INSERT INTO Commande_Produit (commande_id, produit_id) VALUES (?, ?)",
                commandeId, produitId
        );
    }
}
