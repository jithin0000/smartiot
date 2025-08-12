package org.jithin.common.kafka;

import java.time.OffsetDateTime;

public record CreateIoTEvent(String device_id, Double reading,String year_month, OffsetDateTime time_stamp){}
