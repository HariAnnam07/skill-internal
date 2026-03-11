package com.klef.fsad.exam.controller;

import com.klef.fsad.exam.model.SupplierOrder;
import com.klef.fsad.exam.service.SupplierOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * SupplierOrderController - KLEF FSAD Exam
 * Package: com.klef.fsad.exam.controller
 *
 * REST Controller exposing POST and GET endpoints for SupplierOrder operations.
 * Base URL: /api/supplierorders
 */
@RestController
@RequestMapping("/api/supplierorders")
public class SupplierOrderController {

    @Autowired
    private SupplierOrderService supplierOrderService;

    // ============================================================
    //  POST - Add SupplierOrder
    //  URL : POST http://localhost:8080/api/supplierorders/add
    // ============================================================

    /**
     * Adds a new SupplierOrder.
     *
     * The request body MUST include "supplierOrderId" (non-null, manually provided).
     *
     * Sample JSON Body:
     * {
     *   "supplierOrderId": 101,
     *   "name": "Office Supplies Order",
     *   "orderDate": "2024-06-15",
     *   "status": "PENDING",
     *   "supplierName": "ABC Traders",
     *   "totalAmount": 4500.00,
     *   "quantity": 50,
     *   "deliveryAddress": "KLEF University, Vaddeswaram",
     *   "remarks": "Urgent delivery required"
     * }
     */
    @PostMapping("/add")
    public ResponseEntity<String> addSupplierOrder(@RequestBody SupplierOrder supplierOrder) {
        try {
            SupplierOrder saved = supplierOrderService.addSupplierOrder(supplierOrder);
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body("SupplierOrder added successfully with ID: " + saved.getSupplierOrderId());
        } catch (IllegalArgumentException e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Error: " + e.getMessage());
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to add SupplierOrder: " + e.getMessage());
        }
    }

    // ============================================================
    //  GET - Retrieve All SupplierOrders
    //  URL : GET http://localhost:8080/api/supplierorders/all
    // ============================================================

    /**
     * Returns a list of all SupplierOrders stored in the database.
     */
    @GetMapping("/all")
    public ResponseEntity<List<SupplierOrder>> getAllSupplierOrders() {
        List<SupplierOrder> orders = supplierOrderService.getAllSupplierOrders();
        return ResponseEntity.ok(orders);
    }

    // ============================================================
    //  GET - Retrieve SupplierOrder by ID
    //  URL : GET http://localhost:8080/api/supplierorders/{id}
    // ============================================================

    /**
     * Returns a single SupplierOrder identified by its ID.
     *
     * @param id the supplierOrderId path variable
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> getSupplierOrderById(@PathVariable Long id) {
        SupplierOrder order = supplierOrderService.getSupplierOrderById(id);
        if (order != null) {
            return ResponseEntity.ok(order);
        } else {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("SupplierOrder not found with ID: " + id);
        }
    }
}
