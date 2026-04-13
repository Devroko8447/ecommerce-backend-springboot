package com.project.ecommerce.dto;


import lombok.Builder;
import lombok.Data;
import java.util.List;

@Data
@Builder
public class OrderResponseDTO {

    private Long orderId;
    private String status;
    private String userName;
    private List<String> products;
}