package com.example.cervision.repository;

import com.example.cervision.entity.DetailEntity;
import jakarta.persistence.QueryHint;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.QueryHints;

import java.util.List;

public interface DetailRepository extends JpaRepository<DetailEntity, Long> {
    @Query("SELECT d FROM DetailEntity d")
    @QueryHints(@QueryHint(name = "org.hibernate.cacheable", value = "true"))
    List<DetailEntity> findAllBy();
}
