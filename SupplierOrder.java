package com.klef.fsad.exam.model;

import jakarta.persistence.*;
import java.time.LocalDate;

/**
 * SupplierOrder Entity - KLEF FSAD Exam
 * Package: com.klef.fsad.exam.model
 *
 * NOTE: SupplierOrder ID must be provided manually and must NOT be null.
 */
@Entity
@Table(name = "supplier_orders")
public class SupplierOrder {

    // ---- Primary Key (manually provided, NOT auto-generated) ----
    @Id
    @Column(name = "supplier_order_id", nullable = false)
    private Long supplierOrderId;

    // ---- Supplier / Order Name ----
    @Column(name = "name", nullable = false, length = 150)
    private String name;

    // ---- Order Date ----
    @Column(name = "order_date", nullable = false)
    private LocalDate orderDate;

    // ---- Order Status (e.g. PENDING, CONFIRMED, SHIPPED, DELIVERED, CANCELLED) ----
    @Column(name = "status", nullable = false, length = 50)
    private String status;

    // ---- Supplier Name ----
    @Column(name = "supplier_name", nullable = false, length = 150)
    private String supplierName;

    // ---- Total Amount ----
    @Column(name = "total_amount", nullable = false)
    private Double totalAmount;

    // ---- Quantity Ordered ----
    @Column(name = "quantity", nullable = false)
    private Integer quantity;

    // ---- Delivery Address ----
    @Column(name = "delivery_address", length = 255)
    private String deliveryAddress;

    // ---- Remarks / Notes ----
    @Column(name = "remarks", length = 500)
    private String remarks;

    // ============================================================
    //  Constructors
    // ============================================================

    public SupplierOrder() {
    }

    public SupplierOrder(Long supplierOrderId, String name, LocalDate orderDate,
                         String status, String supplierName, Double totalAmount,
                         Integer quantity, String deliveryAddress, String remarks) {
        this.supplierOrderId  = supplierOrderId;
        this.name             = name;
        this.orderDate        = orderDate;
        this.status           = status;
        this.supplierName     = supplierName;
        this.totalAmount      = totalAmount;
        this.quantity         = quantity;
        this.deliveryAddress  = deliveryAddress;
        this.remarks          = remarks;
    }

    // ============================================================
    //  Getters and Setters
    // ============================================================

    public Long getSupplierOrderId() {
        return supplierOrderId;
    }

    public void setSupplierOrderId(Long supplierOrderId) {
        this.supplierOrderId = supplierOrderId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDate orderDate) {
        this.orderDate = orderDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getSupplierName() {
        return supplierName;
    }

    public void setSupplierName(String supplierName) {
        this.supplierName = supplierName;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    // ============================================================
    //  toString
    // ============================================================

    @Override
    public String toString() {
        return "SupplierOrder{" +
                "supplierOrderId="  + supplierOrderId +
                ", name='"          + name + '\'' +
                ", orderDate="      + orderDate +
                ", status='"        + status + '\'' +
                ", supplierName='"  + supplierName + '\'' +
                ", totalAmount="    + totalAmount +
                ", quantity="       + quantity +
                ", deliveryAddress='" + deliveryAddress + '\'' +
                ", remarks='"       + remarks + '\'' +
                '}';
    }
}
