package org.jithin.cassandrawriter.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.cassandra.core.cql.Ordering;
import org.springframework.data.cassandra.core.cql.PrimaryKeyType;
import org.springframework.data.cassandra.core.mapping.PrimaryKeyClass;
import org.springframework.data.cassandra.core.mapping.PrimaryKeyColumn;

import java.io.Serializable;
import java.time.Instant;
import java.util.UUID;

@PrimaryKeyClass
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReadingPrimaryKey implements Serializable {
    @PrimaryKeyColumn(
            name = "year_month",
            type = PrimaryKeyType.PARTITIONED,
            ordinal = 1
    )
    private String yearMonth; // The time bucket, e.g., "2025-08"
    @PrimaryKeyColumn(
            name = "device_id",
            type = PrimaryKeyType.PARTITIONED,
            ordinal = 0
    )
    private UUID deviceId;
    @PrimaryKeyColumn(name = "timestamp",type = PrimaryKeyType.CLUSTERED,ordinal = 0,ordering = Ordering.DESCENDING)
    private Instant eventTimestamp;
}
