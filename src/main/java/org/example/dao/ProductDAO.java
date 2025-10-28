package org.example.dao;

import org.example.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Déclare cette interface comme un bean Spring de type Repository
@Repository
public interface ProductDAO extends JpaRepository<Product, Long> {
    // En étendant JpaRepository, nous héritons des méthodes CRUD de base :
    // - save(Product p) : ajoute ou met à jour un produit
    // - findById(Long id) : récupère un produit par son ID
    // - findAll() : récupère tous les produits
    // - deleteById(Long id) : supprime un produit par son ID
    // - et bien d'autres...

    // Il n'y a pas besoin d'écrire une classe ProductDaoImpl, Spring s'en charge.
}
