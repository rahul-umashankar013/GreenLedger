package com.greenledger.service;

import com.greenledger.model.NormalizedMeasurement;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class BlockchainMintService {

    public void mintIfEligible(
            NormalizedMeasurement m,
            BigDecimal co2ReducedKg) {

        if (co2ReducedKg.compareTo(BigDecimal.valueOf(1000)) >= 0) {
            System.out.println(
                    "Minting 1 carbon credit for project "
                            + m.getProjectId()
            );
        } else {
            System.out.println(
                    "Accumulating CO2: " + co2ReducedKg + " kg"
            );
        }
    }
}
