package com.helppet.controller;

import com.helppet.model.APIResponse;
import com.helppet.service.DonationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/dogs")
public class DonationController {

   @Autowired
   private DonationService service;

   @GetMapping("/breeds/{id}")
    public Mono<APIResponse> getBreedById(@PathVariable int id){
       return service.validateId(id);
   }

   @GetMapping("/teste")
   public String test() {
      return "Controller funcionando";
   }

}
