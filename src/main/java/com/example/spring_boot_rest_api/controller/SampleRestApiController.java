package com.example.spring_boot_rest_api.controller;

import com.example.spring_boot_rest_api.dto.SampleDataRequest;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.web.bind.annotation.*;

import java.time.format.DateTimeFormatter;
import java.time.LocalDateTime;


@RestController
@RequestMapping(value = "/api/samplerestapi")
public class SampleRestApiController {

    private static final DateTimeFormatter DATE_TIME_FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    @GetMapping(value = "/getAllSampleData", produces = MediaType.APPLICATION_JSON_VALUE)
    public String getAllSampleData() {
        JSONArray jsonArray = new JSONArray();

        JSONObject data1 = new JSONObject();
        data1.put("id", 1);
        data1.put("name", "Sample Data 1");
        data1.put("description", "First sample data");
        data1.put("active", true);

        JSONObject data2 = new JSONObject();
        data2.put("id", 2);
        data2.put("name", "Sample Data 2");
        data2.put("description", "Second sample data");
        data2.put("active", false);

        jsonArray.put(data1);
        jsonArray.put(data2);

        JSONObject response = new JSONObject();
        response.put("status", "success");
        response.put("message", "Sample Rest Api Data List");
        response.put("data", jsonArray);
        response.put("total", jsonArray.length());

        return response.toString();
    }

    @PutMapping(value = "/updateSampleData/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public String updateSampleData(@PathVariable("id") long dataId) {
        JSONObject response = new JSONObject();
        response.put("status", "success");
        response.put("message", "Updated");
        response.put("id", dataId);
        response.put("updatedAt", LocalDateTime.now().format(DATE_TIME_FORMATTER));

        return response.toString();
    }

    @DeleteMapping(value = "/deleteSampleData/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public String deleteSampleData(@PathVariable("id") long dataId) {
        JSONObject response = new JSONObject();
        response.put("status", "success");
        response.put("message", "Deleted");
        response.put("id", dataId);
        response.put("deletedAt", LocalDateTime.now().format(DATE_TIME_FORMATTER));

        return response.toString();
    }

    @PostMapping(value = "/addSampleData", produces = MediaType.APPLICATION_JSON_VALUE)
    public String addSampleData(@RequestBody SampleDataRequest jsonData) {
        try {
            JSONObject inputData = new JSONObject(jsonData);

            JSONObject response = new JSONObject();
            response.put("status", "success");
            response.put("message", "Added");
            response.put("data", inputData);
            response.put("createdAt", LocalDateTime.now().format(DATE_TIME_FORMATTER));

            return response.toString();
        } catch (Exception e) {
            JSONObject errorResponse = new JSONObject();
            errorResponse.put("status", "error");
            errorResponse.put("message", "Invalid JSON format");
            errorResponse.put("error", e.getMessage());

            return errorResponse.toString();
        }
    }
}
