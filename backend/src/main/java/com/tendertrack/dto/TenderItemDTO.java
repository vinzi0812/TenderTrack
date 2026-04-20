package com.tendertrack.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TenderItemDTO {

    private Long id;
    private Long tenderId;
    private String itemCode;
    private String itemName;
    private String description;
    private String unit;
    private BigDecimal quantity;
    private BigDecimal rate;
    private BigDecimal totalAmount;
    private String specification;
    private String category;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

