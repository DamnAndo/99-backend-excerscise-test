package com._exercise.nandosan.public_api_service;

import com._exercise.nandosan.public_api_service.dto.UserDto;
import com._exercise.nandosan.public_api_service.dto.UserResponse;
import com._exercise.nandosan.public_api_service.service.PublicApiService;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class PublicApiServiceTest {

    @Test
    void createUser_callsUserService() {
        RestTemplate restTemplate = mock(RestTemplate.class);
        PublicApiService service = new PublicApiService(restTemplate);

        // inject properties manual (untuk test saja)
        service.getClass().getDeclaredFields();

        TestUtils.setField(service, "userBaseUrl", "http://user-service");

        UserDto userDto = UserDto.builder().id(1L).name("Test").build();
        UserResponse resp = UserResponse.builder().user(userDto).build();
        when(restTemplate.postForEntity(
                anyString(),
                any(HttpEntity.class),
                ArgumentMatchers.<Class<UserResponse>>any()
        )).thenReturn(new ResponseEntity<>(resp, HttpStatus.OK));

        UserDto result = service.createUser("Test");
        assertThat(result.getId()).isEqualTo(1L);
    }
}

