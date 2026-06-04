package com.example.TongGo.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class MidtransCallbackDTO {
    
    @JsonProperty("transaction_time")
    private String transactionTime;
    
    @JsonProperty("transaction_status")
    private String transactionStatus; // settlement, pending, deny, cancel, expire, failure
    
    @JsonProperty("transaction_id")
    private String transactionId;
    
    @JsonProperty("status_message")
    private String statusMessage;
    
    @JsonProperty("status_code")
    private String statusCode;
    
    @JsonProperty("merchant_id")
    private String merchantId;
    
    @JsonProperty("masked_card")
    private String maskedCard;
    
    @JsonProperty("gross_amount")
    private String grossAmount;
    
    @JsonProperty("currency")
    private String currency;
    
    @JsonProperty("order_id")
    private String orderId;
    
    @JsonProperty("payment_type")
    private String paymentType;
    
    @JsonProperty("fraud_status")
    private String fraudStatus;
    
    @JsonProperty("approval_code")
    private String approvalCode;
    
    @JsonProperty("signature_key")
    private String signatureKey;
    
    @JsonProperty("bank")
    private String bank;
    
    @JsonProperty("settlement_time")
    private String settlementTime;
    
    @JsonProperty("eci")
    private String eci;
    
    @JsonProperty("channel_response_code")
    private String channelResponseCode;
    
    @JsonProperty("channel_response_message")
    private String channelResponseMessage;
    public MidtransCallbackDTO() {}

    public MidtransCallbackDTO(String transactionTime, String transactionStatus, String transactionId, String statusMessage, String statusCode, String merchantId, String maskedCard, String grossAmount, String currency, String orderId, String paymentType, String fraudStatus, String approvalCode, String signatureKey, String bank, String settlementTime, String eci, String channelResponseCode, String channelResponseMessage) {
        this.transactionTime = transactionTime;
        this.transactionStatus = transactionStatus;
        this.transactionId = transactionId;
        this.statusMessage = statusMessage;
        this.statusCode = statusCode;
        this.merchantId = merchantId;
        this.maskedCard = maskedCard;
        this.grossAmount = grossAmount;
        this.currency = currency;
        this.orderId = orderId;
        this.paymentType = paymentType;
        this.fraudStatus = fraudStatus;
        this.approvalCode = approvalCode;
        this.signatureKey = signatureKey;
        this.bank = bank;
        this.settlementTime = settlementTime;
        this.eci = eci;
        this.channelResponseCode = channelResponseCode;
        this.channelResponseMessage = channelResponseMessage;
    }


    public String getTransactionTime() {
        return transactionTime;
    }

    public void setTransactionTime(String transactionTime) {
        this.transactionTime = transactionTime;
    }

    public String getTransactionStatus() {
        return transactionStatus;
    }

    public void setTransactionStatus(String transactionStatus) {
        this.transactionStatus = transactionStatus;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getStatusMessage() {
        return statusMessage;
    }

    public void setStatusMessage(String statusMessage) {
        this.statusMessage = statusMessage;
    }

    public String getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(String statusCode) {
        this.statusCode = statusCode;
    }

    public String getMerchantId() {
        return merchantId;
    }

    public void setMerchantId(String merchantId) {
        this.merchantId = merchantId;
    }

    public String getMaskedCard() {
        return maskedCard;
    }

    public void setMaskedCard(String maskedCard) {
        this.maskedCard = maskedCard;
    }

    public String getGrossAmount() {
        return grossAmount;
    }

    public void setGrossAmount(String grossAmount) {
        this.grossAmount = grossAmount;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getPaymentType() {
        return paymentType;
    }

    public void setPaymentType(String paymentType) {
        this.paymentType = paymentType;
    }

    public String getFraudStatus() {
        return fraudStatus;
    }

    public void setFraudStatus(String fraudStatus) {
        this.fraudStatus = fraudStatus;
    }

    public String getApprovalCode() {
        return approvalCode;
    }

    public void setApprovalCode(String approvalCode) {
        this.approvalCode = approvalCode;
    }

    public String getSignatureKey() {
        return signatureKey;
    }

    public void setSignatureKey(String signatureKey) {
        this.signatureKey = signatureKey;
    }

    public String getBank() {
        return bank;
    }

    public void setBank(String bank) {
        this.bank = bank;
    }

    public String getSettlementTime() {
        return settlementTime;
    }

    public void setSettlementTime(String settlementTime) {
        this.settlementTime = settlementTime;
    }

    public String getEci() {
        return eci;
    }

    public void setEci(String eci) {
        this.eci = eci;
    }

    public String getChannelResponseCode() {
        return channelResponseCode;
    }

    public void setChannelResponseCode(String channelResponseCode) {
        this.channelResponseCode = channelResponseCode;
    }

    public String getChannelResponseMessage() {
        return channelResponseMessage;
    }

    public void setChannelResponseMessage(String channelResponseMessage) {
        this.channelResponseMessage = channelResponseMessage;
    }

}
