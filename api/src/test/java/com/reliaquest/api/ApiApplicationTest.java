package com.reliaquest.api;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;


@SpringBootTest
@AutoConfigureMockMvc
class ApiApplicationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void createEmployeeWithMissingFieldsReturnsError() throws Exception {
        String json = "{"
            + "\"name\": \"\"," 
            + "\"salary\": 50000"
            + "}";
        mockMvc.perform(MockMvcRequestBuilders.post("/api/v1/employee")
            .contentType("application/json")
            .content(json))
            .andExpect(MockMvcResultMatchers.status().is(500));
    }

    @Test
    void createEmployeeWithInvalidAgeReturnsError() throws Exception {
        String json = "{"
            + "\"name\": \"Test User\"," 
            + "\"salary\": 50000,"
            + "\"age\": 10,"
            + "\"title\": \"Developer\""
            + "}";
        mockMvc.perform(MockMvcRequestBuilders.post("/api/v1/employee")
            .contentType("application/json")
            .content(json))
            .andExpect(MockMvcResultMatchers.status().is(500));
    }

    @Test
    void createEmployeeWithNegativeSalaryReturnsError() throws Exception {
        String json = "{"
            + "\"name\": \"Test User\"," 
            + "\"salary\": -100,"
            + "\"age\": 30,"
            + "\"title\": \"Developer\""
            + "}";
        mockMvc.perform(MockMvcRequestBuilders.post("/api/v1/employee")
            .contentType("application/json")
            .content(json))
            .andExpect(MockMvcResultMatchers.status().is(500));
    }

    @Test
    void getEmployeesByNameSearchWithEmptyStringReturnsNotFoundOrMethodNotAllowed() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/api/v1/employee/search/"))
            .andExpect(result -> {
                int status = result.getResponse().getStatus();
                assert (status == 404 || status == 405);
            });
    }

    @Test
    void deleteEmployeeByIdWithEmptyIdReturnsError() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.delete("/api/v1/employee/"))
            .andExpect(MockMvcResultMatchers.status().is(405));
    }

    @Test
    void contextLoads() {
        // Verifies Spring context loads
    }

    @Test
    void getAllEmployeesReturnsOk() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/api/v1/employee"))
                .andExpect(MockMvcResultMatchers.status().isOk());
    }

    @Test
    void getEmployeesByNameSearchReturnsNotFound() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/api/v1/employee/search/failtxt"))
                .andExpect(MockMvcResultMatchers.status().isNotFound());
    }

    @Test
    void getEmployeeByIdReturnsNotFound() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/api/v1/employee/rweewrw"))
                .andExpect(MockMvcResultMatchers.status().isNotFound());
    }

    @Test
    void getHighestSalaryReturnsOk() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/api/v1/employee/highestSalary"))
                .andExpect(MockMvcResultMatchers.status().isOk());
    }

    @Test
    void getTopTenHighestEarningEmployeeNamesReturnsOk() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/api/v1/employee/topTenHighestEarningEmployeeNames"))
                .andExpect(MockMvcResultMatchers.status().isOk());
    }

    @Test
    void createEmployeeReturnsCreated() throws Exception {
    String json = "{" +
        "\"name\": \"Test User\"," +
        "\"salary\": 50000," +
        "\"age\": 30," +
        "\"title\": \"Developer\"}";
    mockMvc.perform(MockMvcRequestBuilders.post("/api/v1/employee")
        .contentType("application/json")
        .content(json))
        .andExpect(MockMvcResultMatchers.status().isCreated());
    }

    @Test
    void deleteEmployeeByIdReturnsError() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.delete("/api/v1/employee/123"))
                .andExpect(MockMvcResultMatchers.status().isInternalServerError());
    }
}
