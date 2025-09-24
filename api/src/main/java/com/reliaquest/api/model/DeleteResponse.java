package com.reliaquest.api.model;

public class DeleteResponse {
    private boolean data;
    private String status;

    public boolean isData() {
        return data;
    }

    public void setData(boolean data) {
        this.data = data;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "DeleteResponse{" +
                "data=" + data +
                ", status='" + status + '\'' +
                '}';
    }  
}
