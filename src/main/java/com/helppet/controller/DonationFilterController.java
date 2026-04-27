package com.helppet.controller;

import com.helppet.model.APIResponse;
import com.helppet.service.DonationFilterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.List;

@RestController
@RequestMapping("/api/donations")
@CrossOrigin(origins = "http://localhost:5173")
public class DonationFilterController {

    @Autowired
    private DonationFilterService service;

    @GetMapping
    public Mono<List<APIResponse>> getAllPets() {
        return service.fetchAllPets();
    }

    @GetMapping("/{id}")
    public Mono<APIResponse> getPetById(@PathVariable int id) {
        return service.fetchById(id);
    }

    @GetMapping("/filter")
    public Mono<List<APIResponse>> getPetsFiltered(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Integer minAge) {

        if (name != null) {
            return service.filterByName(name);
        }
        if (minAge != null) {
            return service.filterByMinAge(minAge);
        }

        return service.fetchAllPets();
    }

    @GetMapping("/search")
    public Mono<List<APIResponse>> searchPets(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String breed,
            @RequestParam(required = false) Integer minAge) {

        return service.filterPets(name, breed, minAge);
    }
}
