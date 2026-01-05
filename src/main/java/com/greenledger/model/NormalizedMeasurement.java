package com.greenledger.model;

import java.math.BigDecimal;
import java.time.Instant;

public class NormalizedMeasurement {

    private String projectId;
    private String deviceId;
    private Instant timestamp;
    private BigDecimal energyGeneratedKWh;

    public NormalizedMeasurement(
            String projectId,
            String deviceId,
            Instant timestamp,
            BigDecimal energyGeneratedKWh) {
        this.projectId = projectId;
        this.deviceId = deviceId;
        this.timestamp = timestamp;
        this.energyGeneratedKWh = energyGeneratedKWh;
    }

    public String getProjectId() {
        return projectId;
    }

    public String getDeviceId() {
        return deviceId;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public BigDecimal getEnergyGeneratedKWh() {
        return energyGeneratedKWh;
    }
}
