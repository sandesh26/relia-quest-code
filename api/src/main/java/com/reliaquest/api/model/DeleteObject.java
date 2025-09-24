package com.reliaquest.api.model;

public class DeleteObject {
    private String name;

    public DeleteObject(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "DeleteObject{" +
                "name='" + name + '\'' +
                '}';
    }
}
