package com.greenledger.mrv.repository;

import com.greenledger.mrv.model.MRVReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MRVReportRepository extends JpaRepository<MRVReport, Long> {
    // You can add findByProjectIdAndPeriodStartBetween for filtering
}
