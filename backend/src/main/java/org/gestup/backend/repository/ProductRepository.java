package org.gestup.backend.repository;

import org.gestup.backend.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, String> {
    Optional<Product> findByIdAndUserId(String productId, String userId);

    @Query("SELECT p FROM Product p WHERE p.user.id = ?1")
    List<Product> findAllByUserId(String userId);

    List<Product> findAllByIdIn(List<String> ids);

    @Modifying
    @Query("UPDATE Product p SET p.name = :name, p.description = :description, p.price = :price WHERE p.id = :productId AND p.user.id = :userId")
    void updateProductNamePriceAndDescriptionByIdAndUserId(
            @Param("name") String name,
            @Param("description") String description,
            @Param("price") double price,
            @Param("productId") String productId,
            @Param("userId") String userId);

    @Modifying
    @Query("DELETE Product p WHERE p.id = ?1 AND p.user.id = ?2")
    void deleteByIdAndUserId(String productId, String userId);
}
