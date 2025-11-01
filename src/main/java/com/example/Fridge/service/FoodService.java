package com.example.Fridge.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Fridge.model.Food;
import com.example.Fridge.repository.FoodRepository;

@Service
public class FoodService {
	@Autowired
	private final FoodRepository foodRepository;
	//Injeção de dependência
	public FoodService(FoodRepository foodRepository) {
		super();
		this.foodRepository = foodRepository;
	}
	//Listar
	public List<Food> getAll(){return foodRepository.findAll();}
	//Criar
	public Food save(Food food){return foodRepository.save(food);}
	//Deletar
	public void delete(Long id){foodRepository.deleteById(id);}
}
