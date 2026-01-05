package com.greenledger.mrv.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "mrv_reports")
public class MRVReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String projectId;
    private LocalDate periodStart;
    private LocalDate periodEnd;

    private BigDecimal totalEnergyKwh;
    private BigDecimal baselineEnergyKwh;
    private BigDecimal emissionReductionTons;

    private String verificationHash;

    // Default constructor for JPA
    protected MRVReport() {}

    public MRVReport(String projectId, LocalDate periodStart, LocalDate periodEnd,
                     BigDecimal totalEnergyKwh, BigDecimal baselineEnergyKwh,
                     BigDecimal emissionReductionTons, String verificationHash) {
        this.projectId = projectId;
        this.periodStart = periodStart;
        this.periodEnd = periodEnd;
        this.totalEnergyKwh = totalEnergyKwh;
        this.baselineEnergyKwh = baselineEnergyKwh;
        this.emissionReductionTons = emissionReductionTons;
        this.verificationHash = verificationHash;
    }

    // Getters
    public Long getId() { return id; }
    public String getProjectId() { return projectId; }
    public LocalDate getPeriodStart() { return periodStart; }
    public LocalDate getPeriodEnd() { return periodEnd; }
    public BigDecimal getTotalEnergyKwh() { return totalEnergyKwh; }
    public BigDecimal getBaselineEnergyKwh() { return baselineEnergyKwh; }
    public BigDecimal getEmissionReductionTons() { return emissionReductionTons; }
    public String getVerificationHash() { return verificationHash; }
}
