package com.example.cervision.mapper;
import com.example.cervision.dto.BannerViewDto;
import com.example.cervision.entity.BannerEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;



@Mapper(componentModel = "spring")
public interface BannerMapper {
    @Mapping(target = "name", source = "name")
    @Mapping(target = "about", source = "about")
    BannerViewDto mapEntityToViewDto(BannerEntity bannerEntity);

    List<BannerViewDto> mapEntityToViewDtos(List<BannerEntity> bannerEntities);
}
