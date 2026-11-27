package com.rental.vehiclerental.repository;
import com.rental.vehiclerental.entity.AvailabilityBlock; import org.springframework.data.jpa.repository.JpaRepository; import java.util.List;
public interface AvailabilityBlockRepository extends JpaRepository<AvailabilityBlock,Long>{ List<AvailabilityBlock> findByVehicleIdOrderByStartDateAsc(Long vehicleId); }
