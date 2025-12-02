package com._exercise.nandosan.public_api_service.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PublicListingsResponse {
    private boolean result;
    private java.util.List<PublicListingDto> listings;
}
