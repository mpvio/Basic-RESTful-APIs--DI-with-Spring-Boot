package com.example.my_demo.controllers;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import com.example.my_demo.services.NameServiceImpl;
import com.fasterxml.jackson.databind.ObjectMapper;

public class NameControllerTest {

    private MockMvc mockMvc;
    private NameController controller;
    private NameServiceImpl service;
    private final ObjectMapper mapper = new ObjectMapper();

    @BeforeEach
    void setup() {
        service = mock(NameServiceImpl.class);
        controller = new NameController();
        controller.service = service;
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    @Test
    void postAddReturnsIdAndName() throws Exception {
        // Assign
        when(service.addName("Bob")).thenReturn(5);

        // Act & Assert
        mockMvc.perform(post("/api/names")
            .contentType(MediaType.APPLICATION_JSON)
            .content(mapper.writeValueAsString(Map.of("name", "Bob"))))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(5))
            .andExpect(jsonPath("$.name").value("Bob"));
    }

    @Test
    void getByIdFoundAndNotFound() throws Exception {
        // Assign
        when(service.getNameById(1)).thenReturn(Optional.of("Charlie"));
        when(service.getNameById(2)).thenReturn(Optional.empty());

        // Act & Assert (found)
        mockMvc.perform(get("/api/names/1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(1))
            .andExpect(jsonPath("$.name").value("Charlie"));

        // Act & Assert (not found)
        mockMvc.perform(get("/api/names/2"))
            .andExpect(status().isNotFound())
            .andExpect(jsonPath("$.error").value("id not found"));
    }

    @Test
    void getAllReturnsNamesAndCount() throws Exception {
        // Assign
        when(service.getAllNames()).thenReturn(List.of("A","B","C"));

        // Act & Assert
        mockMvc.perform(get("/api/names"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.names[0]").value("A"))
            .andExpect(jsonPath("$.count").value(3));
    }

    @Test
    void putUpdateAndDelete() throws Exception {
        // Assign
        when(service.updateName(1, "Zoe")).thenReturn("A -> Zoe");
        when(service.removeName(2)).thenReturn(true);
        when(service.removeName(3)).thenReturn(false);

        // Act & Assert (update)
        mockMvc.perform(put("/api/names/1/name/Zoe"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.outcome").value("A -> Zoe"));

        // Act & Assert (delete found)
        mockMvc.perform(delete("/api/names/2"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.outcome").value("deleted"));

        // Act & Assert (delete not found)
        mockMvc.perform(delete("/api/names/3"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.outcome").value("id not found"));
    }
}
