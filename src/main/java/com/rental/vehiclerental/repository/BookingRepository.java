package com.rental.vehiclerental.repository;
import com.rental.vehiclerental.entity.Booking; import org.springframework.data.jpa.repository.JpaRepository; import org.springframework.data.jpa.repository.Query; import org.springframework.data.repository.query.Param; import java.time.LocalDate; import java.util.List;
public interface BookingRepository extends JpaRepository<Booking,Long>{
 List<Booking> findByCustomerIdOrderByCreatedAtDesc(Long customerId); List<Booking> findByVehicleOwnerIdOrderByCreatedAtDesc(Long ownerId);
 @Query("select count(b)>0 from Booking b where b.vehicle.id=:vehicleId and b.status in ('PENDING','CONFIRMED','ONGOING') and b.startDate<=:endDate and b.endDate>=:startDate") boolean hasOverlap(@Param("vehicleId") Long vehicleId,@Param("startDate") LocalDate startDate,@Param("endDate") LocalDate endDate);
}
