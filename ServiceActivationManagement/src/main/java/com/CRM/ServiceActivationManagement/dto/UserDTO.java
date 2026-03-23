package com.CRM.ServiceActivationManagement.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Setter
@Getter
public class UserDTO {
    private String name;
    private String password;
    private Boolean admin;
    private ServiceDTO serviceDTO;
}
