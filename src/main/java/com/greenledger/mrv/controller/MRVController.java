package com.greenledger.mrv.controller;

import com.greenledger.mrv.model.MRVReport;
import com.greenledger.mrv.service.MRVService;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@RestController
@RequestMapping("/mrv")
public class MRVController {

    private final MRVService service;

    public MRVController(MRVService service) {
        this.service = service;
    }

    @GetMapping("/generate")
    public MRVReport generate() {
        return service.generateAndSaveReport(
                "TN-SOLAR-001",
                LocalDate.of(2024,1,1),
                LocalDate.of(2024,1,31),
                new BigDecimal("1200"),
                new BigDecimal("200")
        );
    }
}
