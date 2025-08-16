package com.example.versioning.controller;

import com.example.versioning.service.PersonServiceV1;
import com.example.versioning.service.PersonServiceV2;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ParamVersioningController {

    private final PersonServiceV1 personServiceV1;
    private final PersonServiceV2 personServiceV2;

    public ParamVersioningController(PersonServiceV1 personServiceV1, PersonServiceV2 personServiceV2) {
        this.personServiceV1 = personServiceV1;
        this.personServiceV2 = personServiceV2;
    }

    // Parameter Versioning: /api/person?version=1
    @GetMapping(value = "/person", params = "version=1")
    public Object personParamV1(@RequestParam("version") int version) {
        return personServiceV1.getPerson("param");
    }

    // Parameter Versioning: /api/person?version=2
    @GetMapping(value = "/person", params = "version=2")
    public Object personParamV2(@RequestParam("version") int version) {
        return personServiceV2.getPerson("param");
    }
}