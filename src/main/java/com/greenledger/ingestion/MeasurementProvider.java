package com.greenledger.ingestion;

import com.greenledger.model.NormalizedMeasurement;
import java.util.List;

public interface MeasurementProvider {

    List<NormalizedMeasurement> fetchMeasurements();
}
