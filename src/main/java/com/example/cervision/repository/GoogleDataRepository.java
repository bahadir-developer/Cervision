package com.example.cervision.repository;

import com.example.cervision.entity.GoogleDataEntity;
import jakarta.persistence.QueryHint;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.QueryHints;

import java.util.List;

public interface GoogleDataRepository extends JpaRepository<GoogleDataEntity, Long> {
    @Query("SELECT g FROM GoogleDataEntity g")
    @QueryHints(@QueryHint(name = "org.hibernate.cacheable", value = "true"))
    List<GoogleDataEntity> findAllBy();
}
