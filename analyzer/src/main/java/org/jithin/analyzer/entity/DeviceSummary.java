package org.jithin.analyzer.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "device_summary")
@IdClass(SummaryId.class)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DeviceSummary {

    @Id
    private LocalDate summaryDate;

    @Id
    private UUID deviceId;
    private double maxTemperature;
    private double minTemperature;
    private double avgTemperature;
    private long readingCount;
}


























