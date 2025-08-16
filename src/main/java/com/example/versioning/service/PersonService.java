package com.example.versioning.service;

public interface PersonService<T> {
    T getPerson(String context);
}
