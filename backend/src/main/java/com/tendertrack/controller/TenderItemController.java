package com.tendertrack.controller;

import com.tendertrack.dto.TenderItemDTO;
import com.tendertrack.service.TenderItemService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/v1/tender-items")
@Slf4j
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:5173"})
public class TenderItemController {

    @Autowired
    private TenderItemService tenderItemService;

    @PostMapping
    public ResponseEntity<TenderItemDTO> createItem(@RequestBody TenderItemDTO itemDTO) {
        log.info("Creating new tender item: {}", itemDTO.getItemCode());
        TenderItemDTO createdItem = tenderItemService.createItem(itemDTO);
        return new ResponseEntity<>(createdItem, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TenderItemDTO> getItemById(@PathVariable Long id) {
        log.info("Fetching tender item with ID: {}", id);
        TenderItemDTO item = tenderItemService.getItemById(id);
        return ResponseEntity.ok(item);
    }

    @GetMapping("/tender/{tenderId}")
    public ResponseEntity<List<TenderItemDTO>> getItemsByTenderId(@PathVariable Long tenderId) {
        log.info("Fetching items for tender ID: {}", tenderId);
        List<TenderItemDTO> items = tenderItemService.getItemsByTenderId(tenderId);
        return ResponseEntity.ok(items);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TenderItemDTO> updateItem(@PathVariable Long id, @RequestBody TenderItemDTO itemDTO) {
        log.info("Updating tender item with ID: {}", id);
        TenderItemDTO updatedItem = tenderItemService.updateItem(id, itemDTO);
        return ResponseEntity.ok(updatedItem);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteItem(@PathVariable Long id) {
        log.info("Deleting tender item with ID: {}", id);
        tenderItemService.deleteItem(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search/keyword")
    public ResponseEntity<List<TenderItemDTO>> searchByKeyword(@RequestParam String keyword) {
        log.info("Searching tender items with keyword: {}", keyword);
        List<TenderItemDTO> items = tenderItemService.searchByKeyword(keyword);
        return ResponseEntity.ok(items);
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<TenderItemDTO>> findByCategory(@PathVariable String category) {
        log.info("Finding tender items by category: {}", category);
        List<TenderItemDTO> items = tenderItemService.findByCategory(category);
        return ResponseEntity.ok(items);
    }

    @GetMapping("/category/{category}/sorted-by-rate")
    public ResponseEntity<List<TenderItemDTO>> findByCategoryOrderedByRate(@PathVariable String category) {
        log.info("Finding tender items by category {} ordered by rate", category);
        List<TenderItemDTO> items = tenderItemService.findByCategoryOrderedByRate(category);
        return ResponseEntity.ok(items);
    }

    @GetMapping("/rate-range")
    public ResponseEntity<List<TenderItemDTO>> findByRateRange(
            @RequestParam BigDecimal minRate,
            @RequestParam BigDecimal maxRate) {
        log.info("Finding tender items in rate range: {} - {}", minRate, maxRate);
        List<TenderItemDTO> items = tenderItemService.findByRateRange(minRate, maxRate);
        return ResponseEntity.ok(items);
    }
}

