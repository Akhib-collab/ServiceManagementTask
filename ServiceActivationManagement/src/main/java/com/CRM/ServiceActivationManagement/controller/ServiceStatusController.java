package com.CRM.ServiceActivationManagement.controller;

import com.CRM.ServiceActivationManagement.entity.User;
import com.CRM.ServiceActivationManagement.dto.UserDTO;
import com.CRM.ServiceActivationManagement.service.ServiceManagementService;
import com.CRM.ServiceActivationManagement.dto.ServiceDTO;
import com.CRM.ServiceActivationManagement.dto.ServiceItemDTO;
import com.CRM.ServiceActivationManagement.dto.UserServiceDTO;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.CRM.ServiceActivationManagement.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/movies")
public class ServiceStatusController {

    @Autowired
    private UserService userService;
    @Autowired
    private ServiceManagementService serviceManagementService;
    @GetMapping("/users")
    public ResponseEntity<List<User>> getUser(){
        return new ResponseEntity<List<User>>(userService.findAllUsers(), HttpStatus.OK);
    }

    @GetMapping("/users-with-services")
    public ResponseEntity<List<UserServiceDTO>> getUsersWithServices(){
        return ResponseEntity.ok(userService.findAllUsersWithServices());
    }
    @PostMapping("/users")
    public ResponseEntity<String> saveUser(@RequestBody UserDTO userDTO){
        String userId = userService.save(userDTO);
        if (userDTO.getServiceDTO() != null) {
            userDTO.getServiceDTO().setId(userId);
            serviceManagementService.createService(userDTO.getServiceDTO());
        }
        return ResponseEntity.ok(userId);
    }

    @PostMapping("/services")
    public ResponseEntity<ServiceDTO> createService(@RequestBody ServiceDTO serviceDTO) {
        ServiceDTO createdService = serviceManagementService.createService(serviceDTO);
        return new ResponseEntity<>(createdService, HttpStatus.CREATED);
    }

    @PostMapping("/users-with-service")
    public ResponseEntity<ServiceDTO> createUserWithService(@RequestBody UserServiceDTO userServiceDTO) {
        userService.save(userServiceDTO.getUserDTO());
        ServiceDTO createdService = serviceManagementService.createService(userServiceDTO.getServiceDTO());
        return new ResponseEntity<>(createdService, HttpStatus.CREATED);
    }


    @GetMapping("/services")
    public ResponseEntity<List<ServiceDTO>> getAllServices() {
        List<ServiceDTO> services = serviceManagementService.getAllServices();
        return ResponseEntity.ok(services);
    }

    // Get service by ID (String)
    @GetMapping("/services/{id}")
    public ResponseEntity<ServiceDTO> getServiceById(@PathVariable String id) {
        ServiceDTO service = serviceManagementService.getServiceById(id);
        return ResponseEntity.ok(service);
    }

    // Update receivedAmount by service name and ServiceEntity ID
    @PutMapping("/services/{id}/items/{name}/received-amount")
    public ResponseEntity<ServiceDTO> updateReceivedAmount(
            @PathVariable String id,
            @PathVariable String name,
            @RequestBody Double receivedAmount) {
        System.out.println("Received ID: " + id);
        System.out.println("Received Name: " + name);
        System.out.println("Received Amount: " + receivedAmount);

        ServiceDTO updatedService = serviceManagementService.updateReceivedAmount(id, name, receivedAmount);
        return ResponseEntity.ok(updatedService);
    }

//
//    // Update service
//    @PutMapping("/services/{id}")
//    public ResponseEntity<ServiceDTO> updateService(
//            @PathVariable String id,
//            @RequestBody ServiceDTO serviceDTO) {
//        ServiceDTO updatedService = serviceManagementService.updateService(id, serviceDTO);
//        return ResponseEntity.ok(updatedService);
//    }
//
//    // Delete service
//    @DeleteMapping("/services/{id}")
//    public ResponseEntity<String> deleteService(@PathVariable String id) {
//        serviceManagementService.deleteService(id);
//        return ResponseEntity.ok("Service deleted successfully");
//    }
//
//    // Search services by service item name
//    @GetMapping("/services/search")
//    public ResponseEntity<List<ServiceDTO>> searchServices(@RequestParam String name) {
//        List<ServiceDTO> services = serviceManagementService.searchServicesByItemName(name);
//        return ResponseEntity.ok(services);
//    }
//
//    // Get services by active status
//    @GetMapping("/services/active/{status}")
//    public ResponseEntity<List<ServiceDTO>> getServicesByActiveStatus(
//            @PathVariable Boolean status) {
//        List<ServiceDTO> services = serviceManagementService.getServicesByActiveStatus(status);
//        return ResponseEntity.ok(services);
//    }
//
//    // Add a service item to existing service
//    @PostMapping("/services/{id}/items")
//    public ResponseEntity<ServiceDTO> addServiceItem(
//            @PathVariable String id,
//            @RequestBody ServiceItemDTO itemDTO) {
//        ServiceDTO updatedService = serviceManagementService.addServiceItem(id, itemDTO);
//        return ResponseEntity.ok(updatedService);
//    }
}
