package org.example;

import org.example.entities.Product;
import org.example.services.ProductService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import java.util.List;

// Déclare la classe principale de l'application Spring Boot
@SpringBootApplication
@EntityScan(basePackages = "org.example.entities")
@EnableJpaRepositories(basePackages = "org.example.dao")
public class Main {

    // Point d'entrée de l'application Java
    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }

    // Crée un bean CommandLineRunner pour exécuter du code de test au démarrage
    @Bean
    public CommandLineRunner demo(ProductService productService) {
        return (args) -> {
            System.out.println("--- DÉBUT DES TESTS D'INTÉGRATION ---");

            // 1. Test d'insertion
            System.out.println("\n1. Test d'insertion d'un nouveau produit...");
            Product newProduct = new Product("Livre Spring in Action", 45.99, 10);
            Product savedProduct = productService.createProduct(newProduct);
            System.out.println("Produit sauvegardé : " + savedProduct);

            // 2. Test de récupération
            System.out.println("\n2. Test de récupération du produit avec l'ID : " + savedProduct.getId());
            Product foundProduct = productService.getProductById(savedProduct.getId())
                    .orElseThrow(() -> new RuntimeException("Test échoué : produit non trouvé"));
            System.out.println("Produit trouvé : " + foundProduct);

            // 3. Test de mise à jour
            System.out.println("\n3. Test de mise à jour du prix du produit...");
            foundProduct.setPrix(49.99);
            foundProduct.setQuantite(8);
            Product updatedProduct = productService.updateProduct(foundProduct.getId(), foundProduct);
            System.out.println("Produit mis à jour : " + updatedProduct);

            // 4. Affichage de tous les produits
            System.out.println("\n4. Liste de tous les produits en base :\n");
            List<Product> allProducts = productService.getAllProducts();
            allProducts.forEach(p -> System.out.println("-> " + p));

            System.out.println("\n--- FIN DES TESTS D'INTÉGRATION ---");
        };
    }
}
