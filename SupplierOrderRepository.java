package com.klef.fsad.exam.repository;

import com.klef.fsad.exam.model.SupplierOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * SupplierOrderRepository - KLEF FSAD Exam
 * Package: com.klef.fsad.exam.repository
 *
 * Extends JpaRepository to provide built-in CRUD operations.
 * The ID type is Long (matches supplierOrderId in SupplierOrder entity).
 */
@Repository
public interface SupplierOrderRepository extends JpaRepository<SupplierOrder, Long> {

    // ---- Find all orders by status ----
    List<SupplierOrder> findByStatus(String status);

    // ---- Find all orders by supplier name ----
    List<SupplierOrder> findBySupplierName(String supplierName);

    // ---- Custom JPQL: fetch all orders ordered by date descending ----
    @Query("SELECT s FROM SupplierOrder s ORDER BY s.orderDate DESC")
    List<SupplierOrder> findAllOrderedByDateDesc();
}
