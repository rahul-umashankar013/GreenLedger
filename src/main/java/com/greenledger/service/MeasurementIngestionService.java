package com.greenledger.service;

import com.greenledger.ingestion.MeasurementProvider;
import com.greenledger.ingestion.MeasurementProviderFactory;
import com.greenledger.model.NormalizedMeasurement;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class MeasurementIngestionService {

    private final MeasurementProviderFactory factory;
    private final CO2CalculationService co2Service;
    private final BlockchainMintService blockchainService;

    public MeasurementIngestionService(
            MeasurementProviderFactory factory,
            CO2CalculationService co2Service,
            BlockchainMintService blockchainService) {
        this.factory = factory;
        this.co2Service = co2Service;
        this.blockchainService = blockchainService;
    }

    public void ingest() {

        MeasurementProvider provider = factory.getProvider();
        List<NormalizedMeasurement> data = provider.fetchMeasurements();

        for (NormalizedMeasurement m : data) {
            BigDecimal co2 = co2Service.calculate(m);
            blockchainService.mintIfEligible(m, co2);
        }
    }
}
