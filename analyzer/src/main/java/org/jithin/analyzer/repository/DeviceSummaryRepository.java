package org.jithin.analyzer.repository;

import org.jithin.analyzer.entity.DeviceSummary;
import org.jithin.analyzer.entity.SummaryId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DeviceSummaryRepository extends JpaRepository<DeviceSummary, SummaryId> {
}
