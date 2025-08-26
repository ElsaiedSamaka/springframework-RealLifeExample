package com.laurentiuspilca.springframeworke10.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.laurentiuspilca.springframeworke10.models.Product;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for handling product-related database operations.
 * 
 * @Repository annotation:
 *             - Marks this interface as a Data Access Object (DAO)
 *             - Spring Data JPA will automatically create implementation
 *             - Provides CRUD operations and query methods
 */
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Spring Data JPA automatically provides CRUD operations:
    // save(), findById(), findAll(), deleteById(), count(), etc.

    // Custom query methods - Spring Data JPA generates implementation automatically
    Optional<Product> findByName(String name);

    List<Product> findByNameContaining(String namePattern);

    boolean existsByName(String name);

    void deleteByName(String name);
}
