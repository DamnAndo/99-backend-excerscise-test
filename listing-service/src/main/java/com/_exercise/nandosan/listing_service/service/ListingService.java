package com._exercise.nandosan.listing_service.service;

import com._exercise.nandosan.listing_service.model.Listing;
import com._exercise.nandosan.listing_service.repository.ListingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ListingService {

    private final ListingRepository repo;

    public Page<Listing> getListings(Integer pageNum, Integer pageSize, Long userId) {
        Pageable pageable = PageRequest.of(pageNum - 1, pageSize, Sort.by("createdAt").descending());

        if (userId != null) {
            return repo.findByUserId(userId, pageable);
        }
        return repo.findAll(pageable);
    }

    public Listing createListing(Long userId, String listingType, Integer price) {
        Listing l = Listing.builder()
                .userId(userId)
                .listingType(listingType)
                .price(price)
                .build();

        return repo.save(l);
    }
}

