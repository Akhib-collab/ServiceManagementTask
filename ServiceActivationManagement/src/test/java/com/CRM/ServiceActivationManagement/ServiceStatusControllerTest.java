package com.CRM.ServiceActivationManagement;

import com.CRM.ServiceActivationManagement.controller.ServiceStatusController;
import com.CRM.ServiceActivationManagement.dto.ServiceDTO;
import com.CRM.ServiceActivationManagement.entity.User;
import com.CRM.ServiceActivationManagement.service.ServiceManagementService;
import com.CRM.ServiceActivationManagement.service.UserService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;
import java.util.List;

import static org.mockito.Mockito.when;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import org.springframework.http.MediaType;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ServiceStatusController.class)
class ServiceStatusControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ServiceManagementService serviceManagementService;

    @MockitoBean
    private UserService userService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void getUser_returnsListOfUsers() throws Exception {
        User user = new User("u1", "John", "pass", false);
        when(userService.findAllUsers()).thenReturn(List.of(user));

        mockMvc.perform(get("/api/v1/movies/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value("u1"))
                .andExpect(jsonPath("$[0].name").value("John"));
    }

    @Test
    void getUser_returnsEmptyList() throws Exception {
        when(userService.findAllUsers()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/api/v1/movies/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isEmpty());
    }

    @Test
    void getAllServices_returnsListOfServices() throws Exception {
        ServiceDTO service = new ServiceDTO("user1", Collections.emptyList(), "desc");
        when(serviceManagementService.getAllServices()).thenReturn(List.of(service));

        mockMvc.perform(get("/api/v1/movies/services"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value("user1"))
                .andExpect(jsonPath("$[0].description").value("desc"));
    }

    @Test
    void getAllServices_returnsEmptyList() throws Exception {
        when(serviceManagementService.getAllServices()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/api/v1/movies/services"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isEmpty());
    }

    @Test
    void getServiceById_returnsService() throws Exception {
        ServiceDTO service = new ServiceDTO("user1", Collections.emptyList(), "desc");
        when(serviceManagementService.getServiceById("user1")).thenReturn(service);

        mockMvc.perform(get("/api/v1/movies/services/user1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("user1"))
                .andExpect(jsonPath("$.description").value("desc"));
    }

    @Test
    void getServiceById_notFound_returns500() throws Exception {
        when(serviceManagementService.getServiceById("unknown"))
                .thenThrow(new RuntimeException("Service not found with id: unknown"));

        mockMvc.perform(get("/api/v1/movies/services/unknown"))
                .andExpect(status().isInternalServerError());
    }

    @Test
    void updateReceivedAmount_returnsUpdatedService() throws Exception {
        ServiceDTO updated = new ServiceDTO("user1", Collections.emptyList(), "desc");
        when(serviceManagementService.updateReceivedAmount("user1", "internet", 150.0)).thenReturn(updated);

        mockMvc.perform(put("/api/v1/movies/services/user1/items/internet/received-amount")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("150.0"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("user1"));
    }

    @Test
    void updateReceivedAmount_notFound_returns500() throws Exception {
        when(serviceManagementService.updateReceivedAmount("unknown", "internet", 150.0))
                .thenThrow(new RuntimeException("Service not found with id: unknown"));

        mockMvc.perform(put("/api/v1/movies/services/unknown/items/internet/received-amount")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("150.0"))
                .andExpect(status().isInternalServerError());
    }
}
