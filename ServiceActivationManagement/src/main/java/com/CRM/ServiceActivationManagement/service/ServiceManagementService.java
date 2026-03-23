package com.CRM.ServiceActivationManagement.service;

import com.CRM.ServiceActivationManagement.dto.ServiceDTO;
import com.CRM.ServiceActivationManagement.dto.ServiceItemDTO;
import com.CRM.ServiceActivationManagement.entity.ServiceEntity;
import com.CRM.ServiceActivationManagement.entity.ServiceItem;
import com.CRM.ServiceActivationManagement.repository.ServiceManagementRepository;
import com.CRM.ServiceActivationManagement.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ServiceManagementService {

    @Autowired
    private ServiceManagementRepository serviceManagementRepository;
    
    @Autowired
    private UserRepository userRepository;

    // Create a new service
    public ServiceDTO createService(ServiceDTO serviceDTO) {
        if (!userRepository.existsById(serviceDTO.getId())) {
            throw new RuntimeException("User with id " + serviceDTO.getId() + " does not exist");
        }
        
        if (serviceManagementRepository.existsById(serviceDTO.getId())) {
            // Service exists, add new items to existing service
            ServiceEntity existingService = serviceManagementRepository.findById(serviceDTO.getId()).get();
            if (serviceDTO.getServices() != null) {
                existingService.getServices().addAll(serviceDTO.getServices().stream()
                        .map(this::mapToServiceItem)
                        .collect(Collectors.toList()));
            }
            ServiceEntity updatedService = serviceManagementRepository.save(existingService);
            return mapToDTO(updatedService);
        }

        ServiceEntity serviceEntity = mapToEntity(serviceDTO);
        ServiceEntity savedService = serviceManagementRepository.save(serviceEntity);
        return mapToDTO(savedService);
    }

    // Get all services
    public List<ServiceDTO> getAllServices() {
        return serviceManagementRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // Get service by ID
    public ServiceDTO getServiceById(String id) {
        ServiceEntity serviceEntity = serviceManagementRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Service not found with id: " + id));
        return mapToDTO(serviceEntity);
    }

    // Update receivedAmount by service name and ServiceEntity ID
    public ServiceDTO updateReceivedAmount(String serviceEntityId, String serviceName, Double receivedAmount) {
        ServiceEntity serviceEntity = serviceManagementRepository.findById(serviceEntityId)
                .orElseThrow(() -> new RuntimeException("Service not found with id: " + serviceEntityId));
        
        ServiceItem serviceItem = serviceEntity.getServices().stream()
                .filter(item -> item.getName().equals(serviceName))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Service item not found with name: " + serviceName));
        
        serviceItem.setReceivedAmount(receivedAmount);
        ServiceEntity updatedService = serviceManagementRepository.save(serviceEntity);
        return mapToDTO(updatedService);
    }
//
//    // Update service
//    public ServiceDTO updateService(String id, ServiceDTO serviceDTO) {
//        ServiceEntity existingService = serviceManagementRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Service not found with id: " + id));
//
//        existingService.setServices(serviceDTO.getServices().stream()
//                .map(this::mapToServiceItem)
//                .collect(Collectors.toList()));
//        existingService.setDescription(serviceDTO.getDescription());
//
//        ServiceEntity updatedService = serviceManagementRepository.save(existingService);
//        return mapToDTO(updatedService);
//    }
//
//    // Delete service
//    public void deleteService(String id) {
//        if (!serviceManagementRepository.existsById(id)) {
//            throw new RuntimeException("Service not found with id: " + id);
//        }
//        serviceManagementRepository.deleteById(id);
//    }
//
//    // Search services by item name using MongoTemplate
//    public List<ServiceDTO> searchServicesByItemName(String name) {
//        Query query = new Query();
//        query.addCriteria(Criteria.where("services.name").regex(name, "i"));
//
//        List<ServiceEntity> results = mongoTemplate.find(query, ServiceEntity.class);
//        return results.stream()
//                .map(this::mapToDTO)
//                .collect(Collectors.toList());
//    }
//
//    // Get services by active status using MongoTemplate
//    public List<ServiceDTO> getServicesByActiveStatus(Boolean active) {
//        Query query = new Query();
//        query.addCriteria(Criteria.where("services.active").is(active));
//
//        List<ServiceEntity> results = mongoTemplate.find(query, ServiceEntity.class);
//        return results.stream()
//                .map(this::mapToDTO)
//                .collect(Collectors.toList());
//    }
//
//    // Add a service item to existing service
//    public ServiceDTO addServiceItem(String id, ServiceItemDTO itemDTO) {
//        ServiceEntity serviceEntity = serviceManagementRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Service not found with id: " + id));
//
//        ServiceItem newItem = mapToServiceItem(itemDTO);
//        serviceEntity.getServices().add(newItem);
//
//        ServiceEntity updatedService = serviceManagementRepository.save(serviceEntity);
//        return mapToDTO(updatedService);
//    }
//
    // Helper: Convert Entity to DTO
    private ServiceDTO mapToDTO(ServiceEntity serviceEntity) {
        List<ServiceItemDTO> itemDTOs = serviceEntity.getServices().stream()
                .map(item -> new ServiceItemDTO(item.getName(), item.getActive(), item.getProgress(), item.getTotalAmount(), item.getReceivedAmount()))
                .collect(Collectors.toList());

        return new ServiceDTO(
                serviceEntity.getId(),
                itemDTOs,
                serviceEntity.getDescription()
        );
    }
//
    // Helper: Convert DTO to Entity
    private ServiceEntity mapToEntity(ServiceDTO dto) {
        List<ServiceItem> items = dto.getServices() != null ? 
                dto.getServices().stream()
                        .map(this::mapToServiceItem)
                        .collect(Collectors.toList()) : 
                List.of();

        return new ServiceEntity(
                dto.getId(),
                items,
                dto.getDescription()
        );
    }
//
// Helper: Convert ServiceItemDTO to ServiceItem
private ServiceItem mapToServiceItem(ServiceItemDTO dto) {
    return new ServiceItem(dto.getName(), dto.getActive(), dto.getProgress(), dto.getTotalAmount(), dto.getReceivedAmount());
}
}

