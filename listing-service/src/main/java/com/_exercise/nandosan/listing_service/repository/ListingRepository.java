package com._exercise.nandosan.listing_service.repository;

import com._exercise.nandosan.listing_service.model.Listing;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ListingRepository extends JpaRepository<Listing, Long> {

    Page<Listing> findByUserId(Long userId, Pageable pageable);
}

