package com.edu.service;

import com.edu.model.Food;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class FoodService {
    private static final List<Food> foods = new ArrayList<>();

    public void add(Food food) {
        foods.add(food);
    }

    public List<Food> getAll() {
        return foods;
    }
}
