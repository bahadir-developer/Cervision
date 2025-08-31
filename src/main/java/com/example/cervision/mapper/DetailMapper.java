package com.example.cervision.mapper;

import com.example.cervision.dto.DetailViewDto;
import com.example.cervision.entity.DetailEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface DetailMapper {
    @Mapping(target = "name", source = "name")
    @Mapping(target = "count", source = "count")
    DetailViewDto mapEntityToViewDto(DetailEntity detailEntity);

    List<DetailViewDto> mapEntityToDetailDtos(List<DetailEntity> detailEntities);
}
