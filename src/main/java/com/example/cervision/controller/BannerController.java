package com.example.cervision.controller;

import com.example.cervision.dto.BannerViewDto;
import com.example.cervision.service.BannerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/banner")
public class BannerController {

    private final BannerService bannerService;

    @GetMapping("/get")
    public List<BannerViewDto> get(){
        return bannerService.get();
    }
}
