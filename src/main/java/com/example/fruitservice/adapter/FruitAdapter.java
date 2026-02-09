package com.example.fruitservice.adapter;

import com.example.fruitservice.model.Fruit;
import com.example.fruitservice.port.FruitPort;
import com.example.fruitservice.repository.FruitRepository;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class FruitAdapter implements FruitPort {

    private final FruitRepository fruitRepository;

    public FruitAdapter(FruitRepository fruitRepository) {
        this.fruitRepository = fruitRepository;
    }

    @Override
    public List<Fruit> getAllFruits() {
        return fruitRepository.findAll();
    }
}
