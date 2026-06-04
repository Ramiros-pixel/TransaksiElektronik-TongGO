package com.example.TongGo.model;

import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.CascadeType;
import lombok.ToString;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;
import java.util.List;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Enumerated;
import com.fasterxml.jackson.annotation.JsonManagedReference;


@Entity
@Table(name = "orders")
public class orderModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idOrder;
    
    @Column(name = "order_number", nullable = false, unique = true)
    private String orderNumber; // Format: ORD-TIMESTAMP-RANDOM (e.g. ORD-1715000000123-ABC)

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private userModel userId;

    @ManyToOne
    @JoinColumn(name = "table_id", nullable = false)
    private TableModel tableId;

    @Column(name = "total_price", nullable = true)
    private Double totalPrice;

    @Column(name = "status", nullable = false)
    private Paid status;

    @OneToOne(mappedBy = "orderId", cascade = CascadeType.ALL)
    @com.fasterxml.jackson.annotation.JsonIgnore
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private paymentModel payment;

    @OneToMany(mappedBy = "orderId", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private List<orderItemsModel> items;

    @Column(name = "order_time", nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(name = "updated_at", nullable = true)
    private LocalDateTime updatedAt;

    @Column(name = "queue_number", nullable = true)
    private Integer queueNumber;

    @Column(name = "is_delivered", nullable = false)
    private Boolean isDelivered = false;

    public Long getIdOrder() {
        return idOrder;
    }

    public void setIdOrder(Long idOrder) {
        this.idOrder = idOrder;
    }

    public String getOrderNumber() {
        return orderNumber;
    }

    public void setOrderNumber(String orderNumber) {
        this.orderNumber = orderNumber;
    }

    public userModel getUserId() {
        return userId;
    }

    public void setUserId(userModel userId) {
        this.userId = userId;
    }

    public TableModel getTableId() {
        return tableId;
    }

    public void setTableId(TableModel tableId) {
        this.tableId = tableId;
    }

    public Double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(Double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public Paid getStatus() {
        return status;
    }

    public void setStatus(Paid status) {
        this.status = status;
    }

    public paymentModel getPayment() {
        return payment;
    }

    public void setPayment(paymentModel payment) {
        this.payment = payment;
    }

    public List<orderItemsModel> getItems() {
        return items;
    }

    public void setItems(List<orderItemsModel> items) {
        this.items = items;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public Integer getQueueNumber() {
        return queueNumber;
    }

    public void setQueueNumber(Integer queueNumber) {
        this.queueNumber = queueNumber;
    }

    public Boolean isIsDelivered() {
        return isDelivered;
    }

    public void setIsDelivered(Boolean isDelivered) {
        this.isDelivered = isDelivered;
    }

}
