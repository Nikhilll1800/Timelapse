package com.travel.timelapse.service;

import com.travel.timelapse.model.Destination;
import com.travel.timelapse.repository.DestinationRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DestinationService {

    @Autowired
    private DestinationRepo destRepo;
    public List<Destination>allDestination(){
        return destRepo.findAll();
    }

    public void addDestination(Destination destination) {
        destination.setId(null);
        destRepo.save(destination);
    }

    public Destination getOneDestination(Long id){
        return destRepo.findById(id).orElse(null);
    }

    public Destination updateDestination(Destination destination) {
        return destRepo.save(destination);
    }

    public boolean deleteDestination(Long id){
        if(!destRepo.existsById(id)){
            return false;
        }
        destRepo.deleteById(id);
        return true;
    }
}
