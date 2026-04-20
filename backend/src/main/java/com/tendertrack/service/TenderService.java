package com.tendertrack.service;

import com.tendertrack.dto.TenderDTO;
import com.tendertrack.entity.Tender;
import com.tendertrack.repository.TenderRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
@Transactional
public class TenderService {

    @Autowired
    private TenderRepository tenderRepository;

    public TenderDTO createTender(TenderDTO tenderDTO) {
        Tender tender = new Tender();
        tender.setTenderNumber(tenderDTO.getTenderNumber());
        tender.setTitle(tenderDTO.getTitle());
        tender.setDescription(tenderDTO.getDescription());
        tender.setCategory(tenderDTO.getCategory());
        tender.setCreatedDate(tenderDTO.getCreatedDate());
        tender.setClosingDate(tenderDTO.getClosingDate());
        tender.setStatus(tenderDTO.getStatus());

        Tender savedTender = tenderRepository.save(tender);
        log.info("Tender created with ID: {}", savedTender.getId());
        return mapToDTO(savedTender);
    }

    public TenderDTO getTenderById(Long id) {
        return tenderRepository.findById(id)
                .map(this::mapToDTO)
                .orElseThrow(() -> new RuntimeException("Tender not found with ID: " + id));
    }

    public List<TenderDTO> getAllTenders() {
        return tenderRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public TenderDTO updateTender(Long id, TenderDTO tenderDTO) {
        Tender tender = tenderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tender not found with ID: " + id));

        tender.setTitle(tenderDTO.getTitle());
        tender.setDescription(tenderDTO.getDescription());
        tender.setCategory(tenderDTO.getCategory());
        tender.setClosingDate(tenderDTO.getClosingDate());
        tender.setStatus(tenderDTO.getStatus());

        Tender updatedTender = tenderRepository.save(tender);
        log.info("Tender updated with ID: {}", updatedTender.getId());
        return mapToDTO(updatedTender);
    }

    public void deleteTender(Long id) {
        if (!tenderRepository.existsById(id)) {
            throw new RuntimeException("Tender not found with ID: " + id);
        }
        tenderRepository.deleteById(id);
        log.info("Tender deleted with ID: {}", id);
    }

    public List<TenderDTO> searchByKeyword(String keyword) {
        return tenderRepository.searchByKeyword(keyword)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public List<TenderDTO> findByCategory(String category) {
        return tenderRepository.findByCategory(category)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public List<TenderDTO> findByStatus(String status) {
        return tenderRepository.findByStatus(status)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    private TenderDTO mapToDTO(Tender tender) {
        return new TenderDTO(
                tender.getId(),
                tender.getTenderNumber(),
                tender.getTitle(),
                tender.getDescription(),
                tender.getCategory(),
                tender.getCreatedDate(),
                tender.getClosingDate(),
                tender.getStatus(),
                null,
                tender.getCreatedAt(),
                tender.getUpdatedAt()
        );
    }
}

