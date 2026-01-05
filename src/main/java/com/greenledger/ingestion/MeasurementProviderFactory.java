package com.greenledger.ingestion;

import com.greenledger.ingestion.simulator.SolarSimulatorProvider;
import org.springframework.stereotype.Component;

@Component
public class MeasurementProviderFactory {

    private final SolarSimulatorProvider simulatorProvider;

    public MeasurementProviderFactory(SolarSimulatorProvider simulatorProvider) {
        this.simulatorProvider = simulatorProvider;
    }

    public MeasurementProvider getProvider() {
        return simulatorProvider;
    }
}
