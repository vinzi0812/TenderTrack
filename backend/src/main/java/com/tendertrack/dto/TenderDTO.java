package com.tendertrack.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TenderDTO {

    private Long id;
    private String tenderNumber;
    private String title;
    private String description;
    private String category;
    private LocalDateTime createdDate;
    private LocalDateTime closingDate;
    private String status;
    private List<TenderItemDTO> items;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

