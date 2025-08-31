package com.example.cervision.mapper;

import com.example.cervision.dto.GoogleDataViewDto;
import com.example.cervision.entity.GoogleDataEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface GoogleDataMapper {
    @Mapping(target = "URL", source = "URL")
    GoogleDataViewDto mapEntityViewDto(GoogleDataEntity googleDataEntity);

    List<GoogleDataViewDto> mapEntityToViewDtos(List<GoogleDataEntity> googleDataEntities);
}
