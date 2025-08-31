package com.example.cervision.service;

import com.example.cervision.dto.DetailViewDto;
import com.example.cervision.entity.DetailEntity;
import com.example.cervision.mapper.DetailMapper;
import com.example.cervision.repository.DetailRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@RequiredArgsConstructor
@Service
public class DetailService {

    private final DetailRepository detailRepository;
    private final DetailMapper detailMapper;

    public List<DetailViewDto> get(){
        log.info("Detail Service - Get Started...");

        List<DetailEntity> detailEntities = detailRepository.
                findAllBy();
        return detailMapper.
                mapEntityToDetailDtos(detailEntities);
    }
}
