package com.example.electricity_billing_system.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.electricity_billing_system.dto.HomePageResponse;
import com.example.electricity_billing_system.service.HomeService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/home")
@RequiredArgsConstructor
public class HomeController {

    private final HomeService homeService;

    @GetMapping
    public ResponseEntity<HomePageResponse> getHomePage(
            @RequestParam String userId) {

        return ResponseEntity.ok(
                homeService.getHomePage(userId)
        );
    }
}
