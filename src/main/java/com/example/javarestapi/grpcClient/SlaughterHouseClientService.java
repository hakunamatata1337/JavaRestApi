package com.example.javarestapi.grpcClient;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import org.springframework.stereotype.Service;
import slaughterhouse.AnimalsResponse;
import slaughterhouse.AnimalRequest;
import slaughterhouse.AnimalsRequest;
import   slaughterhouse.ProductRequest;
import   slaughterhouse.ProductListResponse;

@Service
public class SlaughterHouseClientService {
    private final slaughterhouse.SlaughterHouseGrpc.SlaughterHouseBlockingStub blockingStub;

    public SlaughterHouseClientService() {
        ManagedChannel channel = ManagedChannelBuilder.forAddress("localhost", 9090).usePlaintext().build();

        blockingStub = slaughterhouse.SlaughterHouseGrpc.newBlockingStub(channel);
    }

    public AnimalsResponse getAnimals() {
        slaughterhouse.AnimalsRequest request = AnimalsRequest.newBuilder().build();
        return blockingStub.getAnimals(request);
    }

    public slaughterhouse.AnimalListResponse getAnimalsByProduct(int productId) {
        slaughterhouse.ProductRequest request = ProductRequest.newBuilder()
                .setProductId(productId)
                .build();
        return blockingStub.getAnimalsByProduct(request);
    }

    public ProductListResponse getProductsByAnimal(int animalId) {
        AnimalRequest request = AnimalRequest.newBuilder()
                .setAnimalId(animalId)
                .build();
        return blockingStub.getProductsByAnimal(request);
    }
}
