package org.example.services;

import org.example.dao.ProductDAO;
import org.example.entities.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

// Déclare cette classe comme un bean Spring de type Service
@Service
public class ProductService {

    // Injection de dépendance du ProductDAO
    private final ProductDAO productDAO;

    @Autowired
    public ProductService(ProductDAO productDAO) {
        this.productDAO = productDAO;
    }

    // Méthode pour créer un produit (transactionnelle)
    @Transactional
    public Product createProduct(Product product) {
        return productDAO.save(product);
    }

    // Méthode pour récupérer un produit par son ID
    @Transactional(readOnly = true)
    public Optional<Product> getProductById(Long id) {
        return productDAO.findById(id);
    }

    // Méthode pour récupérer tous les produits
    @Transactional(readOnly = true)
    public List<Product> getAllProducts() {
        return productDAO.findAll();
    }

    // Méthode pour mettre à jour un produit (transactionnelle)
    @Transactional
    public Product updateProduct(Long id, Product productDetails) {
        Product product = productDAO.findById(id)
                .orElseThrow(() -> new RuntimeException("Produit non trouvé avec l'id : " + id));

        product.setNom(productDetails.getNom());
        product.setPrix(productDetails.getPrix());
        product.setQuantite(productDetails.getQuantite());

        return productDAO.save(product);
    }

    // Méthode pour supprimer un produit (transactionnelle)
    @Transactional
    public void deleteProduct(Long id) {
        productDAO.deleteById(id);
    }
}
