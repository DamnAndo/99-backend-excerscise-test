package com._exercise.nandosan.public_api_service.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PublicListingDto {
    private Long id;
    private String listing_type;
    private Integer price;
    private Long created_at;
    private Long updated_at;
    private UserDto user;
}


