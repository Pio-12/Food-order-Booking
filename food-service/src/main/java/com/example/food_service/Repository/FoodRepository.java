package com.example.food_service.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.food_service.Entity.Food;

@Repository
public interface FoodRepository extends JpaRepository<Food, Long> {
	List<Food> findByRestaurantName(String restaurantName);
	List<Food> findByPriceLessThan(double price);

}
