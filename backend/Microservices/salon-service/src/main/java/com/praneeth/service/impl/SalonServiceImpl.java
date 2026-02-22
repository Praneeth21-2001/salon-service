package com.praneeth.service.impl;

import com.praneeth.exception.ResourceNotFoundException;
import com.praneeth.model.Salon;
import com.praneeth.payload.dto.SalonDTO;
import com.praneeth.payload.dto.UserDTO;
import com.praneeth.repository.SalonRepository;
import com.praneeth.service.SalonService;
import org.springframework.stereotype.Service;

import java.util.List;
@Service

public class SalonServiceImpl implements SalonService {

    private final SalonRepository salonRepository;

    public SalonServiceImpl(SalonRepository salonRepository) {
        this.salonRepository = salonRepository;
    }


    @Override
    public Salon createSalon(SalonDTO req, UserDTO user) {
        Salon salon = new Salon();
        salon.setId(req.getId());
        salon.setAddress(req.getAddress());
        salon.setCity(req.getCity());
        salon.setImages(req.getImages());
        salon.setEmail(req.getEmail());
        salon.setCloseTime(req.getCloseTime());
        salon.setPhoneNumber(req.getPhoneNumber());
        salon.setOpenTime(req.getOpenTime());
        salon.setOwnerId(req.getOwnerId());
        salon.setName(req.getName());
        return salonRepository.save(salon);
    }

    @Override
    public Salon updateSalon(SalonDTO salon, UserDTO user, Long salonId) throws Exception {

        Salon existingSalon = salonRepository.findById(salonId).orElse(null);

        if (existingSalon!=null && salon.getOwnerId().equals(user.getId())){
            existingSalon.setOwnerId(salon.getOwnerId());
            existingSalon.setCity(salon.getCity());
            existingSalon.setImages(salon.getImages());
            existingSalon.setEmail(salon.getEmail());
            existingSalon.setCloseTime(salon.getCloseTime());
            existingSalon.setAddress(salon.getAddress());
            existingSalon.setOpenTime(salon.getOpenTime());
            existingSalon.setPhoneNumber(salon.getPhoneNumber());
            existingSalon.setName(salon.getName());

            return salonRepository.save(existingSalon);

        }
        throw new Exception("Salon not exist");
    }

    @Override
    public List<Salon> getAllSalons() {
        return salonRepository.findAll();
    }

    @Override
    public Salon getSalonById(Long salonId) throws Exception {
        Salon salon = salonRepository.findById(salonId).orElse(null);

        if (salon==null){
            throw new Exception("Salon not exist");
        }
        return salon;
    }

    @Override
    public Salon getSalonByOwnerId(Long ownerId) {
        Salon salon = salonRepository.findByOwnerId(ownerId);
        if (salon == null) {
            throw new ResourceNotFoundException("Salon not found for owner ID: " + ownerId);
        }
        return salon;
    }



    @Override
    public List<Salon> getSalonByCity(String city) {
        return salonRepository.searchSalons(city);
    }
}
