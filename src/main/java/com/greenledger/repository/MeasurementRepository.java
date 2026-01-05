package com.greenledger.repository;

import com.greenledger.model.NormalizedMeasurement;
import java.util.ArrayList;
import java.util.List;

public class MeasurementRepository {

    private static final List<NormalizedMeasurement> STORE = new ArrayList<>();

    public void save(NormalizedMeasurement measurement) {
        STORE.add(measurement);
    }

    public List<NormalizedMeasurement> findAll() {
        return STORE;
    }
}
