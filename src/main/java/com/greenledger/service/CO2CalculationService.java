package com.greenledger.service;

import com.greenledger.model.NormalizedMeasurement;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class CO2CalculationService {

    private static final BigDecimal INDIA_GRID_FACTOR =
            BigDecimal.valueOf(0.82);

    public BigDecimal calculate(NormalizedMeasurement m) {
        return m.getEnergyGeneratedKWh()
                .multiply(INDIA_GRID_FACTOR);
    }
}
