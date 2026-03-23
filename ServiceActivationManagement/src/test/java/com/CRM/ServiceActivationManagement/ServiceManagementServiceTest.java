package com.CRM.ServiceActivationManagement;

import com.CRM.ServiceActivationManagement.dto.ServiceDTO;
import com.CRM.ServiceActivationManagement.entity.ServiceEntity;
import com.CRM.ServiceActivationManagement.entity.ServiceItem;
import com.CRM.ServiceActivationManagement.repository.ServiceManagementRepository;
import com.CRM.ServiceActivationManagement.repository.UserRepository;
import com.CRM.ServiceActivationManagement.service.ServiceManagementService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ServiceManagementServiceTest {

    @Mock
    private ServiceManagementRepository serviceManagementRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private ServiceManagementService serviceManagementService;

    @Test
    void mapToDTO_mapsAllFieldsCorrectly() {
        ServiceItem item = new ServiceItem("internet", true, 50, 1000.0, 500.0);
        ServiceEntity entity = new ServiceEntity("user1", List.of(item), "test desc");
        when(serviceManagementRepository.findAll()).thenReturn(List.of(entity));

        List<ServiceDTO> result = serviceManagementService.getAllServices();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getId()).isEqualTo("user1");
        assertThat(result.get(0).getDescription()).isEqualTo("test desc");
        assertThat(result.get(0).getServices()).hasSize(1);
        assertThat(result.get(0).getServices().get(0).getName()).isEqualTo("internet");
        assertThat(result.get(0).getServices().get(0).getActive()).isTrue();
        assertThat(result.get(0).getServices().get(0).getProgress()).isEqualTo(50);
        assertThat(result.get(0).getServices().get(0).getTotalAmount()).isEqualTo(1000.0);
        assertThat(result.get(0).getServices().get(0).getReceivedAmount()).isEqualTo(500.0);
    }

    @Test
    void mapToDTO_withEmptyServiceItems_returnsEmptyList() {
        ServiceEntity entity = new ServiceEntity("user1", List.of(), "desc");
        when(serviceManagementRepository.findAll()).thenReturn(List.of(entity));

        List<ServiceDTO> result = serviceManagementService.getAllServices();

        assertThat(result.get(0).getServices()).isEmpty();
    }

    @Test
    void mapToDTO_withMultipleItems_mapsAllItems() {
        ServiceItem item1 = new ServiceItem("internet", true, 30, 500.0, 200.0);
        ServiceItem item2 = new ServiceItem("tv", false, 70, 300.0, 150.0);
        ServiceEntity entity = new ServiceEntity("user1", List.of(item1, item2), "desc");
        when(serviceManagementRepository.findAll()).thenReturn(List.of(entity));

        List<ServiceDTO> result = serviceManagementService.getAllServices();

        assertThat(result.get(0).getServices()).hasSize(2);
        assertThat(result.get(0).getServices().get(1).getName()).isEqualTo("tv");
        assertThat(result.get(0).getServices().get(1).getActive()).isFalse();
    }
}
