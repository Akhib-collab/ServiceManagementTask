package com.CRM.ServiceActivationManagement.service;

import com.CRM.ServiceActivationManagement.entity.User;
import com.CRM.ServiceActivationManagement.dto.UserDTO;
import com.CRM.ServiceActivationManagement.dto.UserServiceDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.CRM.ServiceActivationManagement.repository.UserRepository;
import com.CRM.ServiceActivationManagement.service.ServiceManagementService;

import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private ServiceManagementService serviceManagementService;

    public List<User> findAllUsers() {
        return userRepository.findAll();
    }
    public String save(UserDTO dto) {
        User product = User.builder()
                .name(dto.getName())
                .password(dto.getPassword())
                .admin(dto.getAdmin() != null ? dto.getAdmin() : false)
                .build();

        // Save the new product to the database and return its generated ID.
        return userRepository.save(product).getId();
    }

    public List<UserServiceDTO> findAllUsersWithServices() {
        List<User> users = userRepository.findAll();
        return users.stream().map(user -> {
            UserServiceDTO userServiceDTO = new UserServiceDTO();
            UserDTO userDTO = new UserDTO();
            userDTO.setName(user.getName());
            userDTO.setPassword(user.getPassword());
            //userDTO.setAdmin(user.getAdmin());
            userServiceDTO.setUserDTO(userDTO);
            
            try {
                userServiceDTO.setServiceDTO(serviceManagementService.getServiceById(user.getId()));
            } catch (RuntimeException e) {
                // User has no services
            }
            
            return userServiceDTO;
        }).collect(java.util.stream.Collectors.toList());
    }
}
