package com.greenledger.mrv.service;

import com.greenledger.mrv.model.MRVReport;
import com.greenledger.mrv.repository.MRVReportRepository;
import com.greenledger.common.crypto.HashUtil;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.springframework.stereotype.Service;

@Service
public class MRVService {

    private final MRVReportRepository repository;

    public MRVService(MRVReportRepository repository) {
        this.repository = repository;
    }

    public MRVReport generateAndSaveReport(
            String projectId,
            LocalDate start,
            LocalDate end,
            BigDecimal totalEnergyKwh,
            BigDecimal baselineEnergyKwh) {

        BigDecimal emissionFactor = new BigDecimal("0.82");
        BigDecimal emissionReduction =
                totalEnergyKwh.subtract(baselineEnergyKwh).multiply(emissionFactor);

        String canonical = projectId + "|" + start + "|" + end + "|" +
                totalEnergyKwh + "|" + baselineEnergyKwh + "|" + emissionReduction;

        String hash = HashUtil.sha256(canonical);

        MRVReport report = new MRVReport(
                projectId, start, end,
                totalEnergyKwh, baselineEnergyKwh,
                emissionReduction, hash
        );

        return repository.save(report);
    }
}
