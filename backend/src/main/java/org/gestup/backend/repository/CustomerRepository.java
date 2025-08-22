package org.gestup.backend.repository;

import org.gestup.backend.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, String> {
    Optional<Customer> findByIdAndUserId(String customerId, String userId);

    @Query("SELECT c FROM Customer c WHERE c.user.id = ?1")
    List<Customer> findAllByUserId(String customerId);

    @Modifying
    @Query("DELETE Customer c WHERE c.id = ?1 AND c.user.id = ?2")
    void deleteByIdAndUserId(String customerId, String userId);

    @Modifying
    @Query("UPDATE Customer c SET c.name = :name WHERE c.id = :customerId AND c.user.id = :userId")
    int updateCustomerNameByIdAndUserId(
            @Param("name") String customerName,
            @Param("customerId") String customerId,
            @Param("userId") String userId);
}
