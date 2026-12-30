package com.practice.carpooling.controller;

import com.practice.carpooling.dto.response.SystemSummaryResponse;
import com.practice.carpooling.service.SystemSummaryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/system")
@RequiredArgsConstructor
public class SystemSummaryController {
    private final SystemSummaryService systemSummaryService;

    @GetMapping("/summary")
    @ResponseStatus(HttpStatus.OK)
    public SystemSummaryResponse getSummary() {
        return systemSummaryService.getSystemSummary();
    }
}
