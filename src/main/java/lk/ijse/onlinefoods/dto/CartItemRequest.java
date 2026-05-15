package lk.ijse.onlinefoods.dto;

import lombok.Data;

@Data
public class CartItemRequest {
    private Long foodItemId;
    private Integer quantity;
}
