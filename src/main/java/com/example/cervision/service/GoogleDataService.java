package com.example.cervision.service;

import com.example.cervision.dto.GoogleDataViewDto;
import com.example.cervision.entity.GoogleDataEntity;
import com.example.cervision.mapper.GoogleDataMapper;
import com.example.cervision.repository.GoogleDataRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@RequiredArgsConstructor
@Service
public class GoogleDataService {

    private final GoogleDataRepository googleDataRepository;
    private final GoogleDataMapper googleDataMapper;

    public List<GoogleDataViewDto> get() {
        log.info("Google Data - Get Started...");

        List<GoogleDataEntity> googleDataEntities = googleDataRepository.
                findAllBy();
        return googleDataMapper.
                mapEntityToViewDtos(googleDataEntities);
    }
}
