package lk.ijse.onlinefoods.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import lk.ijse.onlinefoods.entities.FoodItem;

@Repository
public interface FoodItemDao extends JpaRepository<FoodItem, Long> {
    List<FoodItem> findByCategoryId(Long categoryId);
}
