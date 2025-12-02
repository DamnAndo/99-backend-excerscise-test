package com._exercise.nandosan.public_api_service.controller;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/public-api")
public class PublicApiController {

    private RestTemplate restTemplate;

    @Value("${listing.service.url}")
    private String listingServiceUrl;

    @Value("${user.service.url}")
    private String userServiceUrl;

    @GetMapping("/listings")
    public ResponseEntity<?> getListings(
            @RequestParam(defaultValue = "1") Integer page_num,
            @RequestParam(defaultValue = "10") Integer page_size,
            @RequestParam(required = false) Long user_id
    ) {
        String url = listingServiceUrl +
                "/listings?page_num=" + page_num +
                "&page_size=" + page_size +
                (user_id != null ? "&user_id=" + user_id : "");

        Map<String, Object> listingResponse = restTemplate.getForObject(url, Map.class);
        List<Map<String, Object>> listings = (List<Map<String, Object>>) listingResponse.get("listings");

        // Add user object to each listing
        for (Map<String, Object> listing : listings) {
            Long uid = Long.valueOf(listing.get("userId").toString());

            Map<String, Object> user = restTemplate.getForObject(
                    userServiceUrl + "/users/" + uid, Map.class
            );

            listing.put("user", user.get("user"));
        }

        return ResponseEntity.ok(
                Map.of(
                        "result", true,
                        "listings", listings
                )
        );
    }

    @PostMapping("/users")
    public ResponseEntity<?> createUser(@RequestBody Map<String, String> body) {
        String name = body.get("name");

        MultiValueMap<String, String> request = new LinkedMultiValueMap<>();
        request.add("name", name);

        Map response = restTemplate.postForObject(userServiceUrl + "/users", request, Map.class);

        return ResponseEntity.ok(response);
    }

    @PostMapping("/listings")
    public ResponseEntity<?> createListing(@RequestBody Map<String, Object> body) {

        MultiValueMap<String, String> request = new LinkedMultiValueMap<>();
        request.add("user_id", body.get("user_id").toString());
        request.add("listing_type", body.get("listing_type").toString());
        request.add("price", body.get("price").toString());

        Map response = restTemplate.postForObject(listingServiceUrl + "/listings", request, Map.class);

        return ResponseEntity.ok(response);
    }


}

