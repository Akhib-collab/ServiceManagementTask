package com.CRM.ServiceActivationManagement.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ServiceItemDTO {
    private String name;
    private Boolean active;
    private Integer progress;
    private Double totalAmount;
    private Double receivedAmount;
}
