package lk.ijse.onlinefoods.service;

import java.util.List;

import lk.ijse.onlinefoods.entities.FoodItem;

public interface FoodService {
    FoodItem createFood(String adminId, FoodItem foodItem);
    FoodItem updateFood(String adminId, Long foodId, FoodItem foodItem);
    void deleteFood(String adminId, Long foodId);
    FoodItem getFoodById(Long foodId);
    List<FoodItem> getAllFoods();
    List<FoodItem> getFoodsByCategory(Long categoryId);
}
