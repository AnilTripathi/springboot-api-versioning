package com.example.versioning.controller;

import com.example.versioning.service.PersonServiceV1;
import com.example.versioning.service.PersonServiceV2;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class PathVersioningController {

    private final PersonServiceV1 personServiceV1;
    private final PersonServiceV2 personServiceV2;

    public PathVersioningController(PersonServiceV1 personServiceV1, PersonServiceV2 personServiceV2) {
        this.personServiceV1 = personServiceV1;
        this.personServiceV2 = personServiceV2;
    }

    // Path Versioning: /api/v1/person
    @GetMapping("/v1/person")
    public Object personPathV1() {
        return personServiceV1.getPerson("path");
    }

    // Path Versioning: /api/v2/person
    @GetMapping("/v2/person")
    public Object personPathV2() {
        return personServiceV2.getPerson("path");
    }
}
