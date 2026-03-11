package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.SupplierOrder;
import com.klef.fsad.exam.repository.SupplierOrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * SupplierOrderServiceImpl - KLEF FSAD Exam
 * Package: com.klef.fsad.exam.service
 *
 * Business logic layer for SupplierOrder operations.
 */
@Service
public class SupplierOrderServiceImpl implements SupplierOrderService {

    @Autowired
    private SupplierOrderRepository supplierOrderRepository;

    // ============================================================
    //  POST - Add SupplierOrder
    // ============================================================

    /**
     * Adds a new SupplierOrder.
     * The supplierOrderId MUST be provided manually in the request body (must NOT be null).
     *
     * @param supplierOrder the order to save
     * @return saved SupplierOrder entity
     * @throws IllegalArgumentException if supplierOrderId is null
     */
    @Override
    public SupplierOrder addSupplierOrder(SupplierOrder supplierOrder) {
        if (supplierOrder.getSupplierOrderId() == null) {
            throw new IllegalArgumentException(
                "SupplierOrder ID must be provided manually and cannot be null.");
        }
        return supplierOrderRepository.save(supplierOrder);
    }

    // ============================================================
    //  GET - Retrieve All SupplierOrders
    // ============================================================

    /**
     * Retrieves all SupplierOrders from the database.
     *
     * @return list of all SupplierOrder entities
     */
    @Override
    public List<SupplierOrder> getAllSupplierOrders() {
        return supplierOrderRepository.findAll();
    }

    // ============================================================
    //  GET - Retrieve SupplierOrder by ID
    // ============================================================

    /**
     * Retrieves a single SupplierOrder by its ID.
     *
     * @param id the supplierOrderId to look up
     * @return the matching SupplierOrder, or null if not found
     */
    @Override
    public SupplierOrder getSupplierOrderById(Long id) {
        Optional<SupplierOrder> optional = supplierOrderRepository.findById(id);
        return optional.orElse(null);
    }
}
