package com.travel.timelapse.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DestinationController {
    @GetMapping("/")
    public ResponseEntity<String> greet(){
        return new ResponseEntity<>("Hello Travellers",HttpStatus.OK);
    }
}
