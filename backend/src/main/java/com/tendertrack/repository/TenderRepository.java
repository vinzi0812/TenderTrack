package com.tendertrack.repository;

import com.tendertrack.entity.Tender;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface TenderRepository extends JpaRepository<Tender, Long> {

    Optional<Tender> findByTenderNumber(String tenderNumber);

    @Query("SELECT t FROM Tender t WHERE t.category = :category ORDER BY t.createdDate DESC")
    List<Tender> findByCategory(@Param("category") String category);

    @Query("SELECT t FROM Tender t WHERE t.status = :status ORDER BY t.closingDate ASC")
    List<Tender> findByStatus(@Param("status") String status);

    @Query("SELECT t FROM Tender t WHERE t.title LIKE %:keyword% OR t.description LIKE %:keyword%")
    List<Tender> searchByKeyword(@Param("keyword") String keyword);

    @Query("SELECT t FROM Tender t WHERE t.closingDate BETWEEN :startDate AND :endDate")
    List<Tender> findByClosingDateBetween(@Param("startDate") LocalDateTime startDate,
                                         @Param("endDate") LocalDateTime endDate);
}

