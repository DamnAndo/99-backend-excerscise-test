package com._exercise.nandosan.public_api_service.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ListingResponse {
    private boolean result;
    private List<ListingDto> listings;


}
