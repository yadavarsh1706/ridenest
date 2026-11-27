package com.rental.vehiclerental.repository;
import com.rental.vehiclerental.entity.VehicleImage; import org.springframework.data.jpa.repository.JpaRepository; import java.util.List; import java.util.Optional;
public interface VehicleImageRepository extends JpaRepository<VehicleImage,Long>{ List<VehicleImage> findByVehicleIdOrderByPrimaryImageDescDisplayOrderAscIdAsc(Long vehicleId); Optional<VehicleImage> findByIdAndVehicleId(Long id,Long vehicleId); long countByVehicleId(Long vehicleId); }
