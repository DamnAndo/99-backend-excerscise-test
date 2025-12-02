package com._exercise.nandosan.public_api_service.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDto {
    private Long id;
    private String name;
    private Long created_at;
    private Long updated_at;
}
