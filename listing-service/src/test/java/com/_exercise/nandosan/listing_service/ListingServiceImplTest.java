package com._exercise.nandosan.listing_service;




import com._exercise.nandosan.listing_service.model.Listing;
import com._exercise.nandosan.listing_service.repository.ListingRepository;
import com._exercise.nandosan.listing_service.service.ListingService;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.springframework.data.domain.*;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class ListingServiceImplTest {

    @Test
    void createListing_shouldReturnDto() {
        ListingRepository repo = mock(ListingRepository.class);
        ListingService service = new ListingService(repo);

        Listing saved = new Listing();
        saved.setId(1L);
        saved.setUserId(2L);
        saved.setListingType("rent");
        saved.setPrice(6000);

        when(repo.save(ArgumentMatchers.any(Listing.class))).thenReturn(saved);

        var dto = service.createListing(2L, "rent", 6000);

        assertThat(dto.getId()).isEqualTo(1L);
        assertThat(dto.getListingType()).isEqualTo("rent");
        verify(repo).save(any(Listing.class));
    }
}

