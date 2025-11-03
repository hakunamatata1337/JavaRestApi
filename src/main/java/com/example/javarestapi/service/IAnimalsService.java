package com.example.javarestapi.service;

import com.example.javarestapi.api.model.Animal;

import java.util.List;

public interface IAnimalsService {

    Animal getAnimal(int id);
    List<Animal> getAnimals();
}
