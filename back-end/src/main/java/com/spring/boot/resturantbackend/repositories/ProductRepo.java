package com.spring.boot.resturantbackend.repositories;

import com.spring.boot.resturantbackend.models.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepo extends JpaRepository<Product, Long> {

    // Simple paged listing
    Page<Product> findAllByOrderByIdAsc(Pageable pageable);

    // Derived query for category with paging
    Page<Product> findAllByCategoryIdOrderByIdAsc(@Param("categoryId") Long categoryId, Pageable pageable);

    // Paged search across name and description (case insensitive)
    @Query("SELECT p FROM Product p WHERE lower(p.name) LIKE lower(concat('%', :key, '%')) OR lower(p.description) LIKE lower(concat('%', :key, '%')) ORDER BY p.id")
    Page<Product> searchByKeyOrderByIdAsc(@Param("key") String key, Pageable pageable);

    // Paged search within a category
    @Query("SELECT p FROM Product p WHERE p.category.id = :categoryId AND (lower(p.name) LIKE lower(concat('%', :key, '%')) OR lower(p.description) LIKE lower(concat('%', :key, '%'))) ORDER BY p.id")
    Page<Product> searchByKeyAndCategoryOrderByIdAsc(@Param("categoryId") Long categoryId, @Param("key") String key, Pageable pageable);

    // Non-paged convenience methods
    List<Product> findAllByCategoryIdOrderByIdAsc(Long categoryId);
    List<Product> findAllByOrderByIdAsc();

    // Single item lookups and existence checks
    Optional<Product> findByNameIgnoreCase(String name);
    boolean existsByNameIgnoreCase(String name);

    // Count helper for pagination UI
    long countByCategoryId(Long categoryId);

    // EntityGraph to fetch category when needed to avoid N+1
    @EntityGraph(attributePaths = {"category"})
    @Query("SELECT p FROM Product p WHERE p.id = :id")
    Optional<Product> findByIdWithCategory(@Param("id") Long id);
}
