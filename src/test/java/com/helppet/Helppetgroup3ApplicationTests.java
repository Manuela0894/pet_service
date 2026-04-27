package com.helppet;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.reactive.server.WebTestClient;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class Helppetgroup3ApplicationTests {

    private WebTestClient webTestClient;

    @Test
    void test() {
        //criação de usuario
        //tratar users de fomra assincrona
        //webClient.post().uri("/users").bodyValue(user)
       //.exchange
        // .expecteBody(User.class)
        //.value(assertEquals) -> orientação a eventos
    }

}
