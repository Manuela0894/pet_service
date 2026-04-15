package com.helppet.service;

import com.helppet.model.APIResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class DonationService {

    private final WebClient webClient;

    private final String TOKEN = "live_gp9qnkdegbRYIaXmCC6LZn55Xus8SJdnDovyZ9ur6eG37KD9mrNjMdFQicYZODYg";

    public DonationService() {
        this.webClient = WebClient.builder()
                .baseUrl("https://api.thedogapi.com/v1")
                .defaultHeader("x-api-key", TOKEN)
                .build();
    }

    public Mono<APIResponse> validateId(int breedId) {
        return this.webClient.get()
                .uri("/breeds/{id}", breedId)
                .retrieve()
                .bodyToMono(APIResponse.class);}

    }
