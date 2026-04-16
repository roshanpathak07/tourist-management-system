package org.example.touristmanagementapi.repository;

import org.example.touristmanagementapi.model.Tourist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ITouristRepo extends JpaRepository<Tourist, Integer> {
}
