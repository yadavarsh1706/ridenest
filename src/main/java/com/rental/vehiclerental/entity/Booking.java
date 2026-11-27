package com.rental.vehiclerental.entity;
import jakarta.persistence.*; import java.time.LocalDate; import java.time.LocalDateTime;
@Entity @Table(name="bookings")
public class Booking {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) @JoinColumn(name="customer_id") private User customer;
 @ManyToOne(optional=false) @JoinColumn(name="vehicle_id") private Vehicle vehicle;
 @Column(nullable=false) private LocalDate startDate; @Column(nullable=false) private LocalDate endDate;
 private long totalDays; private double totalAmount;
 @Column(nullable=false,length=20) private String status="PENDING";
 @Column(nullable=false) private LocalDateTime createdAt=LocalDateTime.now(); private LocalDateTime cancelledAt;
 public Long getId(){return id;} public void setId(Long v){id=v;} public User getCustomer(){return customer;} public void setCustomer(User v){customer=v;} public Vehicle getVehicle(){return vehicle;} public void setVehicle(Vehicle v){vehicle=v;}
 public LocalDate getStartDate(){return startDate;} public void setStartDate(LocalDate v){startDate=v;} public LocalDate getEndDate(){return endDate;} public void setEndDate(LocalDate v){endDate=v;}
 public long getTotalDays(){return totalDays;} public void setTotalDays(long v){totalDays=v;} public double getTotalAmount(){return totalAmount;} public void setTotalAmount(double v){totalAmount=v;}
 public String getStatus(){return status;} public void setStatus(String v){status=v;} public LocalDateTime getCreatedAt(){return createdAt;} public void setCreatedAt(LocalDateTime v){createdAt=v;}
 public LocalDateTime getCancelledAt(){return cancelledAt;} public void setCancelledAt(LocalDateTime v){cancelledAt=v;}
}
