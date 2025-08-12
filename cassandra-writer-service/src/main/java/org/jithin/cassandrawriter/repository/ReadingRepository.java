package org.jithin.cassandrawriter.repository;

import org.jithin.cassandrawriter.entity.ReadingPrimaryKey;
import org.jithin.cassandrawriter.entity.Readings;
import org.springframework.data.cassandra.repository.CassandraRepository;
import org.springframework.data.cassandra.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ReadingRepository extends CassandraRepository<Readings, ReadingPrimaryKey> {

    @Query("SELECT * FROM device_reading_by_month WHERE device_id = ?0 and year_month = ?1 LIMIT 100")
    List<Readings> findFirstHundredReadingOfByDeviceID(UUID deviceID, String year_month);
}
