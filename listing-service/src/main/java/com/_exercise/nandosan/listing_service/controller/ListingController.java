package com._exercise.nandosan.listing_service.controller;

import com._exercise.nandosan.listing_service.model.Listing;
import com._exercise.nandosan.listing_service.service.ListingService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/listings")
@RequiredArgsConstructor
public class ListingController {

    private final ListingService service;

    @GetMapping
    public Map<String, Object> getListings(
            @RequestParam(defaultValue = "1") Integer page_num,
            @RequestParam(defaultValue = "10") Integer page_size,
            @RequestParam(required = false) Long user_id
    ) {

        Page<Listing> result = service.getListings(page_num, page_size, user_id);

        return Map.of(
                "result", true,
                "listings", result.getContent()
        );
    }

    @PostMapping(consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    public Map<String, Object> createListing(
            @RequestParam Long user_id,
            @RequestParam String listing_type,
            @RequestParam Integer price
    ) {
        Listing listing = service.createListing(user_id, listing_type, price);
        return Map.of(
                "result", true,
                "listing", listing
        );
    }

}

