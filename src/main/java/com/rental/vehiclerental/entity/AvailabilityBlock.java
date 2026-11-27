package com.rental.vehiclerental.entity;
import jakarta.persistence.*; import java.time.LocalDate;
@Entity @Table(name="availability_blocks")
public class AvailabilityBlock {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) @JoinColumn(name="vehicle_id") private Vehicle vehicle;
 @Column(nullable=false) private LocalDate startDate; @Column(nullable=false) private LocalDate endDate;
 @Column(length=250) private String reason;
 public Long getId(){return id;} public void setId(Long v){id=v;} public Vehicle getVehicle(){return vehicle;} public void setVehicle(Vehicle v){vehicle=v;}
 public LocalDate getStartDate(){return startDate;} public void setStartDate(LocalDate v){startDate=v;} public LocalDate getEndDate(){return endDate;} public void setEndDate(LocalDate v){endDate=v;} public String getReason(){return reason;} public void setReason(String v){reason=v;}
}
