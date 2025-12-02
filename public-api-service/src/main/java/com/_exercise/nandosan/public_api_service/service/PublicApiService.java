package com._exercise.nandosan.public_api_service.service;


import com._exercise.nandosan.public_api_service.dto.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PublicApiService {

    private final RestTemplate restTemplate;

    @Value("${listing.service.base-url}")
    private String listingBaseUrl;

    @Value("${user.service.base-url}")
    private String userBaseUrl;

    public PublicApiService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public PublicListingsResponse getListings(Integer pageNum, Integer pageSize, Long userId) {
        String url = listingBaseUrl + "/listings";

        UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl(url)
                .queryParam("page_num", pageNum != null ? pageNum : 1)
                .queryParam("page_size", pageSize != null ? pageSize : 10);

        if (userId != null) {
            builder.queryParam("user_id", userId);
        }

        ResponseEntity<ListingResponse> listingResp =
                restTemplate.getForEntity(builder.toUriString(), ListingResponse.class);

        ListingResponse body = listingResp.getBody();
        if (body == null || !body.isResult()) {
            throw new RuntimeException("Failed to get listings");
        }

        List<PublicListingDto> publicListings = body.getListings().stream()
                .map(l -> {
                    // call user-service /users/{id}
                    String userUrl = userBaseUrl + "/users/" + l.getUser_id();
                    UserResponse ur = restTemplate.getForObject(userUrl, UserResponse.class);
                    UserDto user = ur != null ? ur.getUser() : null;

                    return PublicListingDto.builder()
                            .id(l.getId())
                            .listing_type(l.getListing_type())
                            .price(l.getPrice())
                            .created_at(l.getCreated_at())
                            .updated_at(l.getUpdated_at())
                            .user(user)
                            .build();
                })
                .collect(Collectors.toList());

        return PublicListingsResponse.builder()
                .result(true)
                .listings(publicListings)
                .build();
    }

    public UserDto createUser(String name) {
        String url = userBaseUrl + "/users";

        MultiValueMap<String, String> form = new LinkedMultiValueMap<>();
        form.add("name", name);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        HttpEntity<MultiValueMap<String, String>> entity = new HttpEntity<>(form, headers);

        ResponseEntity<UserResponse> resp =
                restTemplate.postForEntity(url, entity, UserResponse.class);

        if (resp.getBody() == null) throw new RuntimeException("failed create user");
        return resp.getBody().getUser();
    }

    public ListingDto createListing(Long userId, String listingType, Integer price) {
        String url = listingBaseUrl + "/listings";

        MultiValueMap<String, String> form = new LinkedMultiValueMap<>();
        form.add("user_id", String.valueOf(userId));
        form.add("listing_type", listingType);
        form.add("price", String.valueOf(price));

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        HttpEntity<MultiValueMap<String, String>> entity = new HttpEntity<>(form, headers);

        ResponseEntity<ListingResponse> resp =
                restTemplate.postForEntity(url, entity, ListingResponse.class);

        if (resp.getBody() == null) throw new RuntimeException("failed create listing");
        return resp.getBody().getListing();
    }
}

