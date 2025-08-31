package com.example.cervision.service;

import com.example.cervision.mapper.BannerMapper;
import com.example.cervision.dto.BannerViewDto;
import com.example.cervision.entity.BannerEntity;
import com.example.cervision.repository.BannerRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@RequiredArgsConstructor
@Service
public class BannerService {

    private final BannerRepository bannerRepository;
    private final BannerMapper bannerMapper;

    public List<BannerViewDto> get(){
        log.info("Banner Service - Get Started...");

        List<BannerEntity> bannerEntities = bannerRepository.
                findAllBy();
        return bannerMapper.
                mapEntityToViewDtos(bannerEntities);
    }
}
