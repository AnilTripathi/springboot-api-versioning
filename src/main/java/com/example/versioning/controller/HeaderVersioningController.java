package com.example.versioning.controller;

import com.example.versioning.service.PersonServiceV1;
import com.example.versioning.service.PersonServiceV2;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HeaderVersioningController {

    private final PersonServiceV1 personServiceV1;
    private final PersonServiceV2 personServiceV2;

    public HeaderVersioningController(PersonServiceV1 personServiceV1, PersonServiceV2 personServiceV2) {
        this.personServiceV1 = personServiceV1;
        this.personServiceV2 = personServiceV2;
    }

    // Header Versioning: X-API-VERSION: 1
    @GetMapping(value = "/person/header", headers = "X-API-VERSION=1")
    public Object personHeaderV1(@RequestHeader("X-API-VERSION") int version) {
        return personServiceV1.getPerson("header");
    }

    // Header Versioning: X-API-VERSION: 2
    @GetMapping(value = "/person/header", headers = "X-API-VERSION=2")
    public Object personHeaderV2(@RequestHeader("X-API-VERSION") int version) {
        return personServiceV2.getPerson("header");
    }
}
