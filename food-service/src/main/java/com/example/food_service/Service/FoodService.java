package com.example.food_service.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.food_service.Entity.Food;
import com.example.food_service.Repository.FoodRepository;

@Service
public class FoodService {
	@Autowired
	private FoodRepository foodRepository;
	public Food addFood(Food food) {
		return foodRepository.save(food);
	}
	public List<Food> getAllFoods() {
		return foodRepository.findAll();
	}
	public List<Food> getFoodsByRestaurantName(String restaurantName) {
		return foodRepository.findByRestaurantName(restaurantName);
	}

}
