package com.praneeth.service.impl;

import com.praneeth.dto.CategoryDTO;
import com.praneeth.dto.SalonDTO;
import com.praneeth.dto.ServiceDTO;
import com.praneeth.model.ServiceOffering;
import com.praneeth.repository.ServiceOfferingRepository;
import com.praneeth.service.ServiceOfferingService;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class ServiceOfferingServiceImpl implements ServiceOfferingService {

    private final ServiceOfferingRepository serviceOfferingRepository;

    public ServiceOfferingServiceImpl(ServiceOfferingRepository serviceOfferingRepository) {
        this.serviceOfferingRepository = serviceOfferingRepository;
    }

    @Override
    public ServiceOffering createService(SalonDTO salonDTO, ServiceDTO serviceDTO, CategoryDTO categoryDTO) {
        ServiceOffering serviceOffering = new ServiceOffering();
        serviceOffering.setCategoryId(categoryDTO.getId());
        serviceOffering.setDescription(serviceDTO.getDescription());
        serviceOffering.setDuration(serviceDTO.getDuration());
        serviceOffering.setName(serviceDTO.getName());
        serviceOffering.setImage(serviceDTO.getImage());
        serviceOffering.setPrice(serviceDTO.getPrice());
        serviceOffering.setSalonId(salonDTO.getId());

        return serviceOfferingRepository.save(serviceOffering);
    }

    @Override
    public ServiceOffering updateService(Long serviceId, ServiceOffering service) throws Exception {

        ServiceOffering serviceOffering = serviceOfferingRepository.findById(serviceId).orElse(null);

        if (serviceOffering==null){
            throw new Exception("Service is not exist with this id"+serviceId);
        }

        serviceOffering.setDescription(service.getDescription());
        serviceOffering.setDuration(service.getDuration());
        serviceOffering.setName(service.getName());
        serviceOffering.setImage(service.getImage());
        serviceOffering.setPrice(service.getPrice());

        return serviceOfferingRepository.save(serviceOffering);
    }

    @Override
    public Set<ServiceOffering> getAllServiceBySalonId(Long salonId, Long categoryId) {
        Set<ServiceOffering> services = serviceOfferingRepository.findBySalonId(salonId);

        if (categoryId!=null){
            services = services.stream().filter((service)->service.getCategoryId()!=null &&
                    service.getCategoryId().equals(categoryId)).collect(Collectors.toSet());
        }
        return services;
    }

    @Override
    public Set<ServiceOffering> getServicesByIds(Set<Long> ids) {
        List<ServiceOffering> services = serviceOfferingRepository.findAllById(ids);
        return new HashSet<>(services);
    }

    @Override
    public ServiceOffering getServiceById(Long id) throws Exception {
        ServiceOffering serviceOffering = serviceOfferingRepository.findById(id).orElse(null);

        if (serviceOffering==null){
            throw new Exception("Service is not exist with this id"+id);
        }

        return serviceOffering;
    }
}
