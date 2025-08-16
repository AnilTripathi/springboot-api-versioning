package com.example.versioning.service;

import com.example.versioning.dto.PersonV2;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
public class PersonServiceV2 implements PersonService<PersonV2> {

    @Override
    public PersonV2 getPerson(String context) {
        return switch (context) {
            case "path" -> new PersonV2("John", "Doe - V2 (path)");
            case "param" -> new PersonV2("Jane", "Doe - V2 (param)");
            case "header" -> new PersonV2("Mark", "Twain - V2 (header)");
            case "produces" -> new PersonV2("Albert", "Einstein - V2 (produces)");
            default -> new PersonV2("Default", "V2");
        };
    }
}
