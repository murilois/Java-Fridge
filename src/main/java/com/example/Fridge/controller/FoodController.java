package com.example.Fridge.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Fridge.model.Food;
import com.example.Fridge.service.FoodService;

@RestController
@RequestMapping("/food")
public class FoodController {
	// Injeção de dependência
	@Autowired
	private final FoodService foodService;

	public FoodController(FoodService foodService) {
		super();
		this.foodService = foodService;
	}
	@GetMapping
	public List<Food> getAll(){
		return foodService.getAll();
	}
	@PostMapping
	public Food create(@RequestBody Food food) {
		return foodService.save(food);
	}
	@DeleteMapping("/{id}")
	public void delete (@PathVariable Long id) {foodService.delete(id);}
	
	/*
	 * GET @GetMapping
	 * POST @PostMapping
	 * PUT
	 * DELETE @DeleteMapping
	 */
}
