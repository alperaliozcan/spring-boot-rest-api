package com.example.spring_boot_rest_api.dto;

import lombok.Data;

@Data
public class SampleDataRequest {

    private String name;
    private String description;

    public SampleDataRequest() {
    }

    public SampleDataRequest(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
