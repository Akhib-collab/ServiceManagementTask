package com.CRM.ServiceActivationManagement.dto;

import lombok.*;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class ServiceDTO {
    private String id;
    private List<ServiceItemDTO> services;
    private String description;
}

