package com.example.javarestapi.api.controller;

import com.example.javarestapi.api.model.Animal;
import com.example.javarestapi.service.AnimalsService;
import com.example.javarestapi.service.IAnimalsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.Date;

@RestController
public class AnimalsController {
    private IAnimalsService animalsService;

    @Autowired
    public AnimalsController(IAnimalsService animalsService) {
        this.animalsService = animalsService;
    }

    @GetMapping("/animals/{id}")
    public Animal getAnimal(@PathVariable Integer id){
        return animalsService.getAnimal(id);
    }

    @GetMapping("/animals")
    public List<Animal> getAnimals(@RequestParam(required = false) String origin,
                                   @RequestParam(required = false)
                                   @DateTimeFormat(pattern = "dd-MM-yyyy") LocalDate dateOfArrival)
    {
        List<Animal> animals = animalsService.getAnimals();
        if(origin != null) {
            animals = animals.stream().filter(animal -> animal.getFarm().equals(origin)).toList();
        }

        if(dateOfArrival != null) {
            ZoneId zoneForComparison = ZoneId.of("UTC");
            animals = animals.stream()
                    .filter(a -> {
                        Date arrival = a.getArrivalAt();
                        if (arrival == null) return false;
                        LocalDate arrivalDate = arrival.toInstant().atZone(zoneForComparison).toLocalDate();
                        return arrivalDate.equals(dateOfArrival);
                    })
                    .toList();
        }
        return animals;
    }
}
