package com.example.cervision.controller;

import com.example.cervision.dto.GoogleDataViewDto;
import com.example.cervision.service.GoogleDataService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/google/datas")
public class GoogleDataController {

    private final GoogleDataService googleDataService;

    @GetMapping("/get")
    public List<GoogleDataViewDto> get(){
        return googleDataService.get();
    }
}

