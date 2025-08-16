package com.example.versioning.service;

import com.example.versioning.dto.PersonV1;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
public class PersonServiceV1 implements PersonService<PersonV1> {

    @Override
    public PersonV1 getPerson(String context) {
        return switch (context) {
            case "path" -> new PersonV1("John Doe - V1 (path)");

            case "param" -> new PersonV1("Jane Doe - V1 (param)");
            case "header" -> new PersonV1("Mark Twain - V1 (header)");
            case "produces" -> new PersonV1("Albert Einstein - V1 (produces)");
            default -> new PersonV1("Default V1");
        };
    }
}
