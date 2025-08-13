package org.jithin.analyzer.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DailySummary {
    private String deviceId;
    private String day; // "YYYY-MM-DD"
    private double maxTemp = -Double.MAX_VALUE;
    private double minTemp = Double.MAX_VALUE;
    private long count = 0;
    private double tempSum = 0.0;

    public DailySummary update(double newTemp) {
        this.maxTemp = Math.max(this.maxTemp, newTemp);
        this.minTemp = Math.min(this.minTemp, newTemp);
        this.count++;
        this.tempSum += newTemp;
        return this;
    }

    public double getAverageTemp() {
        return this.count > 0 ? this.tempSum / this.count : 0.0;
    }
}
