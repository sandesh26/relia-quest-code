
package com.reliaquest.api.model;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.util.List;

public class ApiResponse {
    @JsonFormat(with = JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY)
    private List<Employee> data;
    private String status;

    public List<Employee> getData() {
        return data;
    }

    public void setData(List<Employee> data) {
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
        return "ApiResponse{" + "data=" + data + ", status='" + status + '\'' + '}';
    }
}
