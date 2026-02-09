package com.example.fruitservice.service;

import com.example.fruitservice.model.Fruit;
import com.example.fruitservice.port.FruitPort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FruitService {

    private final FruitPort fruitPort;

    public FruitService(FruitPort fruitPort) {
        this.fruitPort = fruitPort;
    }

    public List<Fruit> getAllFruits() {
        return fruitPort.getAllFruits();
    }
}
