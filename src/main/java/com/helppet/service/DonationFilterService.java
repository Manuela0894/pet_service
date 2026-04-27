package com.helppet.service;

import com.helppet.model.APIResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DonationFilterService {

    private final WebClient webClient;

    private final String TOKEN = "live_gp9qnkdegbRYIaXmCC6LZn55Xus8SJdnDovyZ9ur6eG37KD9mrNjMdFQicYZODYg";

    public DonationFilterService() {
        this.webClient = WebClient.builder().baseUrl("https://api.thedogapi.com/v1")
                .defaultHeader("x-api-key", TOKEN).build();
    }

    public Mono<List<APIResponse>> fetchAllPets() {
        return this.webClient.get().uri("/breeds").retrieve()
                .bodyToFlux(APIResponse.class).collectList();
    }

    public Mono<APIResponse> fetchById(int breedId) {
        return this.webClient.get().uri("/breeds/{id}", breedId)
                .retrieve().bodyToMono(APIResponse.class);
    }

    public Mono<List<APIResponse>> filterByName(String name) {
        return fetchAllPets().map(allDonations -> {
            if (name == null || name.isEmpty()) {
                return allDonations;
            }
            return allDonations.stream().filter(donation ->
                    donation.getName() != null && donation.getName().toLowerCase()
                            .contains((name.toLowerCase()))).collect((Collectors.toList()));
        });
    }

    public Mono<List<APIResponse>> filterByBreed(String breed) {
        return filterByName(breed);
    }

    public Mono<List<APIResponse>> filterByMinAge(Integer minAge) {

        return fetchAllPets().map(allPets -> {
            if (minAge == null || minAge < 0) {
                return allPets;
            }
            return allPets.stream().filter(donation -> {
                        String lifeSpan = donation.getLifeSpan();
                        if (lifeSpan == null || !lifeSpan.contains(("-"))) return false;

                        String[] parts = lifeSpan.split(("-"));
                        int maxAge = Integer.parseInt((parts[1].trim()));

                        return maxAge >= minAge;
                    })

                    .collect(Collectors.toList());
        });
    }

    private boolean checkAge(String lifeSpan, Integer minAge) {
        if (lifeSpan == null || !lifeSpan.contains("-")) return false;

        try {
            String[] parts = lifeSpan.split("-");
            int maxAge = Integer.parseInt(parts[1].trim());

            return maxAge >= minAge;
        } catch (Exception e) {
            return false;
        }
    }

    public Mono<List<APIResponse>> filterPets(String name, String breed, Integer minAge) {
        return fetchAllPets().map(allPets -> {
            return allPets.stream().filter(pet -> {
                boolean matchName = (name == null || (pet.getName() != null && pet.getName()
                        .toLowerCase().contains(name.toLowerCase())));

                boolean matchBreed = (breed == null || (pet.getBreedGroup() != null && pet.getBreedGroup()
                        .toLowerCase().contains(breed.toLowerCase())));

                boolean matchAge = true;
                if (minAge != null) {
                    matchAge = checkAge(pet.getLifeSpan(), minAge);
                }

                return matchName && matchBreed && matchAge;
            }).collect(Collectors.toList());
        });
    }


}
