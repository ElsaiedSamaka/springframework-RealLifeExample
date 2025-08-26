package com.laurentiuspilca.springframeworke10.services;

import com.laurentiuspilca.springframeworke10.models.Product;
import com.laurentiuspilca.springframeworke10.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Service class containing business logic for product operations.
 * 
 * @Service annotation:
 *          - Marks this class as a service layer component
 *          - Indicates that this class holds business logic
 *          - Makes this class a Spring-managed component
 */
@Service
@Transactional
public class ProductService {

    /**
     * Repository dependency for database operations.
     * 
     * @Autowired annotation injects the ProductRepository bean.
     */
    @Autowired
    private ProductRepository productRepository;

    /**
     * Business method to add a new product.
     * This method acts as a bridge between the web layer (controller)
     * and the data access layer (repository).
     * 
     * @param name - The name of the product to be added
     * @return The saved product entity
     * 
     *         In a real application, this method might contain:
     *         - Input validation
     *         - Business rules enforcement
     *         - Transaction management
     *         - Logging
     */
    public Product addProduct(String name) {
        Product product = new Product(name);
        return productRepository.save(product);
    }

    public Product addProduct(Product product) {
        return productRepository.save(product);
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    public Optional<Product> getProductByName(String name) {
        return productRepository.findByName(name);
    }

    public List<Product> searchProductsByName(String namePattern) {
        return productRepository.findByNameContaining(namePattern);
    }

    public Product updateProduct(Long id, String newName) {
        Optional<Product> productOpt = productRepository.findById(id);
        if (productOpt.isPresent()) {
            Product product = productOpt.get();
            product.setName(newName);
            return productRepository.save(product);
        }
        return null;
    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    public void deleteProductByName(String name) {
        productRepository.deleteByName(name);
    }

    public boolean existsByName(String name) {
        return productRepository.existsByName(name);
    }
}
