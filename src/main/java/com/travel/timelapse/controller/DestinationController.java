package com.travel.timelapse.controller;

import com.travel.timelapse.model.Destination;
import com.travel.timelapse.service.DestinationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class DestinationController {

    @Autowired
    DestinationService destinationService;
    @GetMapping("/")
    public ResponseEntity<String> greet(){
        return new ResponseEntity<>("Hello Travellers",HttpStatus.OK);
    }

    @GetMapping("/destination")
    public ResponseEntity<List<Destination>> allDestinations(){
        List<Destination> dest=destinationService.allDestination();
//        if(dest.isEmpty()){
//            return new ResponseEntity<>(dest,HttpStatus.NOT_FOUND);
//        }
            return new ResponseEntity<>(dest,HttpStatus.OK);
    }

    @PostMapping("/destination")
    public ResponseEntity<?> addDestination(@RequestBody Destination destination){
//        System.out.println(destination);
        destinationService.addDestination(destination);
        return new ResponseEntity<>("Successfully created",HttpStatus.CREATED);
    }

    @GetMapping("/destination/{id}")
    public ResponseEntity<?> getSingleDestination(@PathVariable Long id){
        Destination dest=destinationService.getOneDestination(id);
        if(dest==null)return new ResponseEntity<>("Something went wrong",HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(dest,HttpStatus.OK);
    }

    @PutMapping("/destination/{id}")
    public ResponseEntity<?>updateDestination(@PathVariable Long id,@RequestBody Destination destination){
        Destination dest=null;
        Destination destById=destinationService.getOneDestination(id);
        if(destById==null)return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        try{
            destination.setId(id);
            dest=destinationService.updateDestination(destination);
        }
        catch (Exception e){
            return new ResponseEntity<>("Failed to update",HttpStatus.BAD_REQUEST);
        }
        if(dest!=null)return new ResponseEntity<>("Updated Successfully",HttpStatus.OK);

        return new ResponseEntity<>(dest,HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @DeleteMapping("/destination/{id}")
    public ResponseEntity<?> deleteDestination(@PathVariable Long id){
        if(destinationService.deleteDestination(id)) return new ResponseEntity<>("Successfully deleted",HttpStatus.OK);
        return new ResponseEntity<>("Something went wrong",HttpStatus.NOT_FOUND);

    }
}
