package com.example.TongGo.dto;

public class PaymentResponseDTO {
    
    private Long paymentId;
    
    private Long orderId;
    
    private String midtransId;
    
    private String redirectUrl;
    
    private String paymentStatus;
    
    private Double amount;
    
    private Boolean success;

    private String message;

    public static PaymentResponseDTO error(String message) {
        return new PaymentResponseDTO(null, null, null, null, null, null, false, message);
    }
    public PaymentResponseDTO() {}

    public PaymentResponseDTO(Long paymentId, Long orderId, String midtransId, String redirectUrl, String paymentStatus, Double amount, Boolean success, String message) {
        this.paymentId = paymentId;
        this.orderId = orderId;
        this.midtransId = midtransId;
        this.redirectUrl = redirectUrl;
        this.paymentStatus = paymentStatus;
        this.amount = amount;
        this.success = success;
        this.message = message;
    }


    public Long getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(Long paymentId) {
        this.paymentId = paymentId;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public String getMidtransId() {
        return midtransId;
    }

    public void setMidtransId(String midtransId) {
        this.midtransId = midtransId;
    }

    public String getRedirectUrl() {
        return redirectUrl;
    }

    public void setRedirectUrl(String redirectUrl) {
        this.redirectUrl = redirectUrl;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public Boolean isSuccess() {
        return success;
    }

    public void setSuccess(Boolean success) {
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

}
