package com.example.lab4;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpEntity;
import org.springframework.http.MediaType;


import static org.assertj.core.api.Assertions.assertThat;

@ActiveProfiles("test")
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class HttpIntegrationTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void createAddressBook_shouldReturnOkAndBody() {
        AddressBook payload = new AddressBook();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<AddressBook> req = new HttpEntity<>(payload, headers);

        ResponseEntity<AddressBook> response =
                restTemplate.postForEntity(url("/api/addressbooks"), req, AddressBook.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        AddressBook created = response.getBody();
        assertThat(created).isNotNull();
        assertThat(created.getId()).isNotNull();
    }

    @Test
    void getAddressBooks_shouldReturnList() {
        ResponseEntity<AddressBook[]> response =
                restTemplate.getForEntity(url("/api/addressbooks"), AddressBook[].class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotEmpty();
    }

    private String url(String path) {
        return "http://localhost:" + port + path;
    }
}
