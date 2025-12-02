package com._exercise.nandosan.public_api_service.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ListingDto {
    private Long id;
    private Long user_id;
    private Integer price;
    private String listing_type;
    private Long created_at;
    private Long updated_at;
}




