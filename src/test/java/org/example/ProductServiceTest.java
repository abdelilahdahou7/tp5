package org.example;

import org.example.entities.Product;
import org.example.services.ProductService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

// Lance le contexte Spring Boot pour les tests d'intégration
@SpringBootTest
// Assure que chaque test s'exécute dans une transaction qui est annulée à la fin
@Transactional
public class ProductServiceTest {

    // Injection du service à tester
    @Autowired
    private ProductService productService;

    // Test complet du cycle de vie d'un produit (Création, Lecture, Mise à jour)
    @Test
    public void testProductLifecycle() {
        // 1. Création
        Product productToCreate = new Product("Souris Gamer", 65.00, 50);
        Product savedProduct = productService.createProduct(productToCreate);

        // Vérifie que le produit a bien été sauvegardé et qu'un ID lui a été assigné
        assertNotNull(savedProduct.getId(), "L\u0027ID du produit ne devrait pas être nul après sauvegarde.");
        assertEquals("Souris Gamer", savedProduct.getNom());

        // 2. Lecture
        Product foundProduct = productService.getProductById(savedProduct.getId())
                .orElse(null);

        // Vérifie que le produit a bien été retrouvé
        assertNotNull(foundProduct, "Le produit devrait être trouvé en base.");
        assertEquals(savedProduct.getId(), foundProduct.getId());

        // 3. Mise à jour
        foundProduct.setPrix(59.99);
        Product updatedProduct = productService.updateProduct(foundProduct.getId(), foundProduct);

        // Vérifie que la mise à jour a été prise en compte
        assertNotNull(updatedProduct, "Le produit mis à jour ne devrait pas être nul.");
        assertEquals(59.99, updatedProduct.getPrix(), "Le prix du produit aurait dû être mis à jour.");

        // 4. Suppression (optionnel, mais bon à tester)
        productService.deleteProduct(updatedProduct.getId());
        boolean isPresentAfterDelete = productService.getProductById(updatedProduct.getId()).isPresent();
        assertFalse(isPresentAfterDelete, "Le produit ne devrait plus exister après sa suppression.");
    }
}
