package com.example.TongGo.dto;

public class PaymentRequestDTO {
    
    private Long orderId;
    
    private Double amount;
    
    private String paymentType; // snap, bank_transfer, credit_card, etc
    
    private String customerName;
    
    private String customerEmail;
    
    private String customerPhone;
    public PaymentRequestDTO() {}

    public PaymentRequestDTO(Long orderId, Double amount, String paymentType, String customerName, String customerEmail, String customerPhone) {
        this.orderId = orderId;
        this.amount = amount;
        this.paymentType = paymentType;
        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.customerPhone = customerPhone;
    }


    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getPaymentType() {
        return paymentType;
    }

    public void setPaymentType(String paymentType) {
        this.paymentType = paymentType;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    public String getCustomerPhone() {
        return customerPhone;
    }

    public void setCustomerPhone(String customerPhone) {
        this.customerPhone = customerPhone;
    }

}
