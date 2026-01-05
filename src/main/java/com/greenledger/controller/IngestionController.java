package com.greenledger.controller;

import com.greenledger.service.MeasurementIngestionService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class IngestionController {

    private final MeasurementIngestionService service;

    public IngestionController(MeasurementIngestionService service) {
        this.service = service;
    }

    @PostMapping("/ingest")
    public String ingest() {
        service.ingest();
        return "Ingestion completed";
    }
}
