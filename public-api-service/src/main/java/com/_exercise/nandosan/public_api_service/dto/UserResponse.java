package com._exercise.nandosan.public_api_service.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserResponse {
    private boolean result;
    private UserDto user;
}
