package com.travel.timelapse;

import com.travel.timelapse.controller.DestinationController;
import com.travel.timelapse.model.Destination;
import com.travel.timelapse.repository.DestinationRepo;
import com.travel.timelapse.service.DestinationService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class DestinationWriteTest {
    private final DestinationRepo repo = mock(DestinationRepo.class);
    private final DestinationController controller = new DestinationController();

    @BeforeEach
    void setup() {
        DestinationService service = new DestinationService();
        ReflectionTestUtils.setField(service, "destRepo", repo);
        ReflectionTestUtils.setField(controller, "destinationService", service);
    }

    @Test
    void postClearsSuppliedId() {
        Destination body = Destination.builder().id(99L).build();
        assertEquals(HttpStatus.CREATED, controller.addDestination(body).getStatusCode());
        verify(repo).save(body);
        assertNull(body.getId());
    }

    @Test
    void putUsesPathIdEvenWhenBodyDisagrees() {
        Destination body = Destination.builder().id(99L).build();
        when(repo.findById(3L)).thenReturn(Optional.of(new Destination()));
        when(repo.save(body)).thenReturn(body);
        assertEquals(HttpStatus.OK, controller.updateDestination(3L, body).getStatusCode());
        verify(repo).save(body);
        assertEquals(3L, body.getId());
    }

    @Test
    void putDoesNotCreateMissingDestination() {
        when(repo.findById(3L)).thenReturn(Optional.empty());
        assertEquals(HttpStatus.NOT_FOUND, controller.updateDestination(3L, new Destination()).getStatusCode());
        verify(repo, never()).save(any());
    }
}
