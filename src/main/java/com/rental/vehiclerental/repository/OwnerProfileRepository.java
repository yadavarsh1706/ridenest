package com.rental.vehiclerental.repository;
import com.rental.vehiclerental.entity.OwnerProfile; import org.springframework.data.jpa.repository.JpaRepository; import java.util.Optional; import java.util.List;
public interface OwnerProfileRepository extends JpaRepository<OwnerProfile,Long>{ Optional<OwnerProfile> findByUserId(Long userId); List<OwnerProfile> findByVerifiedFalse(); }
