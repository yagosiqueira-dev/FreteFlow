package br.com.freteflow.repository;

import br.com.freteflow.entity.Freight;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public interface FreightRepository extends JpaRepository<Freight, UUID>, JpaSpecificationExecutor<Freight> {

    List<Freight> findByDriverIdAndFreightDateGreaterThanEqualAndFreightDateLessThanOrderByFreightDateAsc(
            UUID driverId, LocalDateTime startDate, LocalDateTime endExclusive);

    List<Freight> findByVehicleIdAndFreightDateGreaterThanEqualAndFreightDateLessThanOrderByFreightDateAsc(
            UUID vehicleId, LocalDateTime start, LocalDateTime endExclusive);

    @Query("select min(f.freightDate) from Freight f")
    LocalDateTime earliestFreightDate();

    @Query("select max(f.freightDate) from Freight f")
    LocalDateTime latestFreightDate();
}
