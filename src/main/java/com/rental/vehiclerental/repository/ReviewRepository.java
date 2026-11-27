package com.rental.vehiclerental.repository;
import com.rental.vehiclerental.entity.Review; import org.springframework.data.jpa.repository.JpaRepository; import java.util.List; import java.util.Optional;
public interface ReviewRepository extends JpaRepository<Review,Long>{ List<Review> findByVehicleIdOrderByCreatedAtDesc(Long vehicleId); Optional<Review> findByBookingId(Long bookingId); long countByVehicleId(Long vehicleId); }
