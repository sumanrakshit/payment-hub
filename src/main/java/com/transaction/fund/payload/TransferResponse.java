package com.transaction.fund.payload;

public class TransferResponse {
    private String clientTransactionId;
    private String status;
    private String message;

    public String getClientTransactionId() {
        return clientTransactionId;
    }

    public void setClientTransactionId(String clientTransactionId) {
        this.clientTransactionId = clientTransactionId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
    public TransferResponse(String clientTransactionId, String status, String message) {
        this.clientTransactionId = clientTransactionId;
        this.status = status;
        this.message = message;
    }
}
