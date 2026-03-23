package com.CRM.ServiceActivationManagement.repository;

import com.CRM.ServiceActivationManagement.entity.ServiceEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ServiceManagementRepository extends MongoRepository<ServiceEntity, String> {

    boolean existsById(String id);

}

