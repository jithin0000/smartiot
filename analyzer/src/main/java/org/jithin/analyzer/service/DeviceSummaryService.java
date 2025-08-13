package org.jithin.analyzer.service;

import org.jithin.analyzer.entity.DeviceSummary;
import org.jithin.analyzer.repository.DeviceSummaryRepository;
import org.springframework.stereotype.Service;

@Service
public class DeviceSummaryService {
    private final DeviceSummaryRepository deviceSummaryRepository;

    public DeviceSummaryService(DeviceSummaryRepository deviceSummaryRepository) {
        this.deviceSummaryRepository = deviceSummaryRepository;
    }


    public DeviceSummary save(DeviceSummary deviceSummary) {
        return deviceSummaryRepository.save(deviceSummary);
    }
}
