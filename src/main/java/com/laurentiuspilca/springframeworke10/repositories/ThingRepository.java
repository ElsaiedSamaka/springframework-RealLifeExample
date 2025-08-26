package com.laurentiuspilca.springframeworke10.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.laurentiuspilca.springframeworke10.models.Thing;

import java.util.List;
import java.util.Optional;

@Repository
public interface ThingRepository extends JpaRepository<Thing, Long> {

    // Spring Data JPA automatically provides CRUD operations:
    // save(), findById(), findAll(), deleteById(), etc.

    // Custom query methods - Spring Data JPA generates implementation automatically
    Optional<Thing> findByName(String name);

    List<Thing> findByPrice(int price);

    List<Thing> findByPriceGreaterThan(int price);

    List<Thing> findByPriceLessThan(int price);

    // Custom JPQL query
    @Query("SELECT t FROM Thing t WHERE t.price BETWEEN :minPrice AND :maxPrice")
    List<Thing> findByPriceRange(@Param("minPrice") int minPrice, @Param("maxPrice") int maxPrice); // Native SQL query
                                                                                                    // (if needed)

    @Query(value = "SELECT * FROM thing WHERE name LIKE CONCAT('%', :namePattern, '%')", nativeQuery = true)
    List<Thing> findByNamePattern(@Param("namePattern") String namePattern);
}
