package com.CRM.ServiceActivationManagement.repository;

import com.CRM.ServiceActivationManagement.entity.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends MongoRepository<User, String> {
}
