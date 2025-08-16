package com.example.versioning.controller;

import com.example.versioning.service.PersonServiceV1;
import com.example.versioning.service.PersonServiceV2;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ProducesVersioningController {

    private final PersonServiceV1 personServiceV1;
    private final PersonServiceV2 personServiceV2;

    public ProducesVersioningController(PersonServiceV1 personServiceV1, PersonServiceV2 personServiceV2) {
        this.personServiceV1 = personServiceV1;
        this.personServiceV2 = personServiceV2;
    }

    // Produces Versioning: Accept: application/vnd.company.app-v1+json
    @GetMapping(value = "/person/produces", produces = "application/vnd.company.app-v1+json")
    public Object personProducesV1() {
        return personServiceV1.getPerson("produces");
    }

    // Produces Versioning: Accept: application/vnd.company.app-v2+json
    @GetMapping(value = "/person/produces", produces = "application/vnd.company.app-v2+json")
    public Object personProducesV2() {
        return personServiceV2.getPerson("produces");
    }
}
