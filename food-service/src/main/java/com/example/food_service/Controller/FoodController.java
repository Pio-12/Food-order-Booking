package com.example.food_service.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.food_service.Entity.Food;
import com.example.food_service.Service.FoodService;

@RestController
@RequestMapping("/foods")
public class FoodController {
	@Autowired
	private FoodService foodService;
	@PostMapping("/add")
	public Food addFood(@RequestBody Food food) {
		return foodService.addFood(food);
	}
	@GetMapping("/all")
	public List<Food> getAllFoods() {
		return foodService.getAllFoods();
	}
	@GetMapping("/restaurant/{name}")
	public List<Food> getFoodsByRestaurantName(@PathVariable String name) {
		return foodService.getFoodsByRestaurantName(name);
	}
	


}
