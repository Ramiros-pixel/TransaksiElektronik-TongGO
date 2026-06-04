package com.example.TongGo.model;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.ToString;
import lombok.EqualsAndHashCode;
import com.fasterxml.jackson.annotation.JsonBackReference;


@Entity
@Table(name = "order_items")
public class orderItemsModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id_item_Order;
    
    @ManyToOne
    @JoinColumn(name = "order_id", nullable = false)
    @JsonBackReference
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private orderModel orderId;

    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)
    private productsModel productId;

    @Column(name = "quantity", nullable = false)
    private Double quantity;

    @Column(name = "subtotal", nullable = false)
    private Double subtotal;


    public Long getId_item_Order() {
        return id_item_Order;
    }

    public void setId_item_Order(Long id_item_Order) {
        this.id_item_Order = id_item_Order;
    }

    public orderModel getOrderId() {
        return orderId;
    }

    public void setOrderId(orderModel orderId) {
        this.orderId = orderId;
    }

    public productsModel getProductId() {
        return productId;
    }

    public void setProductId(productsModel productId) {
        this.productId = productId;
    }

    public Double getQuantity() {
        return quantity;
    }

    public void setQuantity(Double quantity) {
        this.quantity = quantity;
    }

    public Double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(Double subtotal) {
        this.subtotal = subtotal;
    }

}
