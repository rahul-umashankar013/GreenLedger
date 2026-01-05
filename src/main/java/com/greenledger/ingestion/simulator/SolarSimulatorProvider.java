package com.greenledger.ingestion.simulator;

import com.greenledger.ingestion.MeasurementProvider;
import com.greenledger.model.NormalizedMeasurement;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@Component
public class SolarSimulatorProvider implements MeasurementProvider {

    @Override
    public List<NormalizedMeasurement> fetchMeasurements() {

        NormalizedMeasurement measurement =
                new NormalizedMeasurement(
                        "TN_SOLAR_001",   // projectId
                        "INV_01",         // inverter id
                        Instant.now(),    // timestamp
                        BigDecimal.valueOf(5.4) // kWh generated
                );

        return List.of(measurement);
    }
}
