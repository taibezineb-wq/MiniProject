package com.example.gestion_commandes.DAO;

import com.example.gestion_commandes.model.Commande;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CommandeDAO {

    private final JdbcTemplate jdbcTemplate;

    public CommandeDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void save(Long produitId, int quantite, double total) {
        jdbcTemplate.update(
                "INSERT INTO commande (produit_id, quantite, total) VALUES (?, ?, ?)",
                produitId, quantite, total
        );
    }
    public List<Commande> findAll() {

        String sql = """
            SELECT c.id, c.produit_id AS produitId, c.quantite,c.total,c.date_commande AS dateCommande,
            p.nom AS produitNom
            FROM commande c
            JOIN produit p ON c.produit_id = p.id
            ORDER BY c.date_commande DESC
        """;

        return jdbcTemplate.query(sql,
                new BeanPropertyRowMapper<>(Commande.class));
    }

}
