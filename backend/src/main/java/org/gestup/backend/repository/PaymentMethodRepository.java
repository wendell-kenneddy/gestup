package org.gestup.backend.repository;

import org.gestup.backend.model.PaymentMethod;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface PaymentMethodRepository extends JpaRepository<PaymentMethod, String> {
    @Modifying
    @Query("UPDATE PaymentMethod pm SET pm.name = :name WHERE pm.id = :id")
    int updateNameById(@Param("name") String name, @Param("id") String id);
}
