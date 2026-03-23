package com.CRM.ServiceActivationManagement.entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ServiceItem {
    private String name;
    private Boolean active;
    private Integer progress;// 0-100
    private Double totalAmount;
    private Double receivedAmount;
}
