package org.jithin.cassandrawriter.entity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.cassandra.core.cql.Ordering;
import org.springframework.data.cassandra.core.cql.PrimaryKeyType;
import org.springframework.data.cassandra.core.mapping.PrimaryKey;
import org.springframework.data.cassandra.core.mapping.PrimaryKeyColumn;
import org.springframework.data.cassandra.core.mapping.Table;

import java.time.Instant;
import java.util.UUID;

@Table("device_reading_by_month")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Readings {


    @PrimaryKey
    private ReadingPrimaryKey readingPrimaryKey;
    private double reading;

}
