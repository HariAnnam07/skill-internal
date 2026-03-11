package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.SupplierOrder;

import java.util.List;

/**
 * SupplierOrderService Interface - KLEF FSAD Exam
 * Package: com.klef.fsad.exam.service
 */
public interface SupplierOrderService {

    // ---- Add a new SupplierOrder (POST) ----
    SupplierOrder addSupplierOrder(SupplierOrder supplierOrder);

    // ---- Get all SupplierOrders (GET) ----
    List<SupplierOrder> getAllSupplierOrders();

    // ---- Get SupplierOrder by ID (GET) ----
    SupplierOrder getSupplierOrderById(Long id);
}
