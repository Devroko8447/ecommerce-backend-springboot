package com.project.ecommerce.dto;

import lombok.Data;
import java.util.List;

@Data
public class OrderRequestDTO {
    private Long userId;
    private List<Long> productIds;
}