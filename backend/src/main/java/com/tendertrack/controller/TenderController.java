package com.tendertrack.controller;

import com.tendertrack.dto.TenderDTO;
import com.tendertrack.service.TenderService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/tenders")
@Slf4j
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:5173"})
public class TenderController {

    @Autowired
    private TenderService tenderService;

    @PostMapping
    public ResponseEntity<TenderDTO> createTender(@RequestBody TenderDTO tenderDTO) {
        log.info("Creating new tender: {}", tenderDTO.getTenderNumber());
        TenderDTO createdTender = tenderService.createTender(tenderDTO);
        return new ResponseEntity<>(createdTender, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TenderDTO> getTenderById(@PathVariable Long id) {
        log.info("Fetching tender with ID: {}", id);
        TenderDTO tender = tenderService.getTenderById(id);
        return ResponseEntity.ok(tender);
    }

    @GetMapping
    public ResponseEntity<List<TenderDTO>> getAllTenders() {
        log.info("Fetching all tenders");
        List<TenderDTO> tenders = tenderService.getAllTenders();
        return ResponseEntity.ok(tenders);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TenderDTO> updateTender(@PathVariable Long id, @RequestBody TenderDTO tenderDTO) {
        log.info("Updating tender with ID: {}", id);
        TenderDTO updatedTender = tenderService.updateTender(id, tenderDTO);
        return ResponseEntity.ok(updatedTender);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTender(@PathVariable Long id) {
        log.info("Deleting tender with ID: {}", id);
        tenderService.deleteTender(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search/keyword")
    public ResponseEntity<List<TenderDTO>> searchByKeyword(@RequestParam String keyword) {
        log.info("Searching tenders with keyword: {}", keyword);
        List<TenderDTO> tenders = tenderService.searchByKeyword(keyword);
        return ResponseEntity.ok(tenders);
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<TenderDTO>> findByCategory(@PathVariable String category) {
        log.info("Finding tenders by category: {}", category);
        List<TenderDTO> tenders = tenderService.findByCategory(category);
        return ResponseEntity.ok(tenders);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<TenderDTO>> findByStatus(@PathVariable String status) {
        log.info("Finding tenders by status: {}", status);
        List<TenderDTO> tenders = tenderService.findByStatus(status);
        return ResponseEntity.ok(tenders);
    }
}

