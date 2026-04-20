package com.tendertrack.repository;

import com.tendertrack.entity.TenderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface TenderItemRepository extends JpaRepository<TenderItem, Long> {

    @Query("SELECT ti FROM TenderItem ti WHERE ti.tender.id = :tenderId")
    List<TenderItem> findByTenderId(@Param("tenderId") Long tenderId);

    @Query("SELECT ti FROM TenderItem ti WHERE ti.itemCode = :itemCode")
    Optional<TenderItem> findByItemCode(@Param("itemCode") String itemCode);

    @Query("SELECT ti FROM TenderItem ti WHERE ti.category = :category")
    List<TenderItem> findByCategory(@Param("category") String category);

    @Query("SELECT ti FROM TenderItem ti WHERE ti.itemName LIKE %:keyword% OR ti.description LIKE %:keyword%")
    List<TenderItem> searchByKeyword(@Param("keyword") String keyword);

    @Query("SELECT ti FROM TenderItem ti WHERE ti.rate BETWEEN :minRate AND :maxRate ORDER BY ti.rate ASC")
    List<TenderItem> findByRateBetween(@Param("minRate") BigDecimal minRate,
                                       @Param("maxRate") BigDecimal maxRate);

    @Query("SELECT ti FROM TenderItem ti WHERE ti.category = :category ORDER BY ti.rate ASC")
    List<TenderItem> findByCategoryOrderedByRate(@Param("category") String category);
}

