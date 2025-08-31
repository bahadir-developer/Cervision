package com.example.cervision.controller;

import com.example.cervision.dto.DetailViewDto;
import com.example.cervision.service.DetailService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/detail")
public class DetailController {

    private final DetailService detailService;

    @GetMapping("/get")
    public List<DetailViewDto> get(){
        return detailService.get();
    }
}
