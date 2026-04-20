package com.tendertrack.service;

import com.tendertrack.dto.TenderItemDTO;
import com.tendertrack.entity.TenderItem;
import com.tendertrack.repository.TenderItemRepository;
import com.tendertrack.repository.TenderRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
@Transactional
public class TenderItemService {

    @Autowired
    private TenderItemRepository tenderItemRepository;

    @Autowired
    private TenderRepository tenderRepository;

    public TenderItemDTO createItem(TenderItemDTO itemDTO) {
        TenderItem item = new TenderItem();
        item.setTender(tenderRepository.findById(itemDTO.getTenderId())
                .orElseThrow(() -> new RuntimeException("Tender not found")));
        item.setItemCode(itemDTO.getItemCode());
        item.setItemName(itemDTO.getItemName());
        item.setDescription(itemDTO.getDescription());
        item.setUnit(itemDTO.getUnit());
        item.setQuantity(itemDTO.getQuantity());
        item.setRate(itemDTO.getRate());
        item.setTotalAmount(itemDTO.getQuantity().multiply(itemDTO.getRate()));
        item.setSpecification(itemDTO.getSpecification());
        item.setCategory(itemDTO.getCategory());

        TenderItem savedItem = tenderItemRepository.save(item);
        log.info("Tender item created with ID: {}", savedItem.getId());
        return mapToDTO(savedItem);
    }

    public TenderItemDTO getItemById(Long id) {
        return tenderItemRepository.findById(id)
                .map(this::mapToDTO)
                .orElseThrow(() -> new RuntimeException("Tender item not found with ID: " + id));
    }

    public List<TenderItemDTO> getItemsByTenderId(Long tenderId) {
        return tenderItemRepository.findByTenderId(tenderId)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public TenderItemDTO updateItem(Long id, TenderItemDTO itemDTO) {
        TenderItem item = tenderItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tender item not found with ID: " + id));

        item.setItemName(itemDTO.getItemName());
        item.setDescription(itemDTO.getDescription());
        item.setUnit(itemDTO.getUnit());
        item.setQuantity(itemDTO.getQuantity());
        item.setRate(itemDTO.getRate());
        item.setTotalAmount(itemDTO.getQuantity().multiply(itemDTO.getRate()));
        item.setSpecification(itemDTO.getSpecification());
        item.setCategory(itemDTO.getCategory());

        TenderItem updatedItem = tenderItemRepository.save(item);
        log.info("Tender item updated with ID: {}", updatedItem.getId());
        return mapToDTO(updatedItem);
    }

    public void deleteItem(Long id) {
        if (!tenderItemRepository.existsById(id)) {
            throw new RuntimeException("Tender item not found with ID: " + id);
        }
        tenderItemRepository.deleteById(id);
        log.info("Tender item deleted with ID: {}", id);
    }

    public List<TenderItemDTO> searchByKeyword(String keyword) {
        return tenderItemRepository.searchByKeyword(keyword)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public List<TenderItemDTO> findByCategory(String category) {
        return tenderItemRepository.findByCategory(category)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public List<TenderItemDTO> findByRateRange(BigDecimal minRate, BigDecimal maxRate) {
        return tenderItemRepository.findByRateBetween(minRate, maxRate)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public List<TenderItemDTO> findByCategoryOrderedByRate(String category) {
        return tenderItemRepository.findByCategoryOrderedByRate(category)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    private TenderItemDTO mapToDTO(TenderItem item) {
        return new TenderItemDTO(
                item.getId(),
                item.getTender().getId(),
                item.getItemCode(),
                item.getItemName(),
                item.getDescription(),
                item.getUnit(),
                item.getQuantity(),
                item.getRate(),
                item.getTotalAmount(),
                item.getSpecification(),
                item.getCategory(),
                item.getCreatedAt(),
                item.getUpdatedAt()
        );
    }
}

