package com.example.Fridge.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Fridge.model.Food;

public interface FoodRepository extends JpaRepository<Food, Long>{
}
