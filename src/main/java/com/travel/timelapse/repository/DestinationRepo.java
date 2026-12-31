package com.travel.timelapse.repository;

import com.travel.timelapse.model.Destination;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DestinationRepo extends JpaRepository<Destination,Long> {
}
