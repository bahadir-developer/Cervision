package com.example.cervision.repository;

import com.example.cervision.entity.BannerEntity;
import jakarta.persistence.QueryHint;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.QueryHints;

import java.util.List;

public interface BannerRepository extends JpaRepository<BannerEntity, Long> {
    @Query("SELECT b FROM BannerEntity b")
    @QueryHints(@QueryHint(name = "org.hibernate.cacheable", value = "true"))
    List<BannerEntity> findAllBy();
}
