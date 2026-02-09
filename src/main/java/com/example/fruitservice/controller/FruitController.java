package com.example.fruitservice.controller;

import com.example.fruitservice.constant.FruitConstants;
import com.example.fruitservice.model.Fruit;
import com.example.fruitservice.service.FruitService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(FruitConstants.API_BASE_PATH)
public class FruitController {

    private final FruitService fruitService;

    public FruitController(FruitService fruitService) {
        this.fruitService = fruitService;
    }

    @GetMapping(FruitConstants.GET_FRUITS_PATH)
    public List<Fruit> getFruits() {
        return fruitService.getAllFruits();
    }
}
