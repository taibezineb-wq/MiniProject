package com.example.gestion_commandes.DAO;

import com.example.gestion_commandes.model.Produit;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ProduitDAO {

    private final JdbcTemplate jdbcTemplate;

    public ProduitDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // INSERT
    public void save(Produit p) {
        String sql = "INSERT INTO produit (nom, descr, prix, quantite, image) VALUES (?, ?, ?, ?, ?)";
        jdbcTemplate.update(sql,
                p.getNom(),
                p.getDescr(),
                p.getPrix(),
                p.getQuantite(),
                p.getImage()
        );
    }

    // SELECT ALL
    public List<Produit> findAll() {
        String sql = "SELECT * FROM produit";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            Produit p = new Produit();
            p.setId(rs.getLong("id"));
            p.setNom(rs.getString("nom"));
            p.setDescr(rs.getString("descr"));
            p.setPrix(rs.getDouble("prix"));
            p.setQuantite(rs.getInt("quantite"));
            p.setImage(rs.getBytes("image"));
            return p;
        });
    }

    // SELECT BY ID
    public Produit findById(Long id) {
        String sql = "SELECT * FROM produit WHERE id = ?";
        return jdbcTemplate.queryForObject(sql, (rs, rowNum) -> {
            Produit p = new Produit();
            p.setId(rs.getLong("id"));
            p.setNom(rs.getString("nom"));
            p.setDescr(rs.getString("descr"));
            p.setPrix(rs.getDouble("prix"));
            p.setQuantite(rs.getInt("quantite"));
            p.setImage(rs.getBytes("image"));
            return p;
        }, id);
    }

    // UPDATE PRODUIT
    public void update(Produit p) {
        String sql = "UPDATE produit SET nom=?, descr=?, prix=?, quantite=?, image=? WHERE id=?";
        jdbcTemplate.update(sql,
                p.getNom(),
                p.getDescr(),
                p.getPrix(),
                p.getQuantite(),
                p.getImage(),
                p.getId()
        );
    }

    // UPDATE QUANTITÉ
    public int updateQuantite(Long id, int quantite) {
        return jdbcTemplate.update(
                "UPDATE produit SET quantite = ? WHERE id = ?",
                quantite,
                id
        );
    }


    // DELETE
    public void delete(Long id) {
        jdbcTemplate.update("DELETE FROM produit WHERE id = ?", id);
    }
}
