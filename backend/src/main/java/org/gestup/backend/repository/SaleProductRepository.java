package org.gestup.backend.repository;

import org.gestup.backend.model.SaleProduct;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface SaleProductRepository extends JpaRepository<SaleProduct, String> {
        @Query("DELETE SaleProduct sp WHERE sp.id = :id AND sp.sale.id = :saleId")
        @Modifying
        void deleteByIdAndSaleId(@Param("id") String id, @Param("saleId") String saleId);

        @Query("UPDATE SaleProduct sp SET sp.quantity = :quantity, sp.discountPercentage = :discountPercentage " +
                        "WHERE sp.id = :id AND sp.sale.id = :saleId")
        @Modifying
        void updateByIdAndSaleId(
                        @Param("quantity") int quantity,
                        @Param("discountPercentage") double discountPercentage,
                        @Param("id") String id,
                        @Param("saleId") String saleId);
}
