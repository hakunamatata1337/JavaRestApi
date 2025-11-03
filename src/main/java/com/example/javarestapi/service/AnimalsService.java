package com.example.javarestapi.service;

import com.example.javarestapi.api.model.Animal;
import com.example.javarestapi.grpcClient.SlaughterHouseClientService;
import com.google.protobuf.Timestamp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
public class AnimalsService implements IAnimalsService{

    private final SlaughterHouseClientService slaughterHouseClientService;
    @Autowired
    public AnimalsService(SlaughterHouseClientService slaughterHouseClientService) {
        this.slaughterHouseClientService = slaughterHouseClientService;
    }

    public Animal getAnimal(int id){
        List<slaughterhouse.Animal> protoAnimals = slaughterHouseClientService.getAnimals().getAnimalsList();

        Animal foundAnimal = null;

        for (slaughterhouse.Animal protoAnimal : protoAnimals) {
            if(protoAnimal.getAnimalId() == id){
                foundAnimal= new Animal();
                foundAnimal.setRegistrationNo(protoAnimal.getAnimalId());

                Timestamp ts = protoAnimal.getArrivalDate();
                Date date = new Date(ts.getSeconds() * 1000L);
                foundAnimal.setArrivalAt(date);
                foundAnimal.setWeight(protoAnimal.getWeight());
                foundAnimal.setType(protoAnimal.getType());
                foundAnimal.setFarm(protoAnimal.getFarm());
            }
        }

        return foundAnimal;
    }

    public List<Animal> getAnimals(){
        List<slaughterhouse.Animal> protoAnimals = slaughterHouseClientService.getAnimals().getAnimalsList();
        List<Animal> animals = new ArrayList<>();

        for (slaughterhouse.Animal protoAnimal : protoAnimals) {
            Animal animal = new Animal();
            animal.setRegistrationNo(protoAnimal.getAnimalId());

            Timestamp ts = protoAnimal.getArrivalDate();
            Date date = new Date(ts.getSeconds() * 1000L);
            animal.setArrivalAt(date);
            animal.setWeight(protoAnimal.getWeight());
            animal.setType(protoAnimal.getType());
            animal.setFarm(protoAnimal.getFarm());
            animals.add(animal);
        }

        return animals;
    }
}
