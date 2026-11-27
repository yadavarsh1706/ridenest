package com.rental.vehiclerental.entity;
import jakarta.persistence.*; import java.time.LocalDateTime;
@Entity @Table(name="reviews", uniqueConstraints=@UniqueConstraint(columnNames={"booking_id"}))
public class Review {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @OneToOne(optional=false) @JoinColumn(name="booking_id",unique=true) private Booking booking;
 @ManyToOne(optional=false) @JoinColumn(name="customer_id") private User customer;
 @ManyToOne(optional=false) @JoinColumn(name="vehicle_id") private Vehicle vehicle;
 @Column(nullable=false) private int rating; @Column(length=1200) private String comment;
 @Column(nullable=false) private LocalDateTime createdAt=LocalDateTime.now();
 public Long getId(){return id;} public void setId(Long v){id=v;} public Booking getBooking(){return booking;} public void setBooking(Booking v){booking=v;}
 public User getCustomer(){return customer;} public void setCustomer(User v){customer=v;} public Vehicle getVehicle(){return vehicle;} public void setVehicle(Vehicle v){vehicle=v;}
 public int getRating(){return rating;} public void setRating(int v){rating=v;} public String getComment(){return comment;} public void setComment(String v){comment=v;} public LocalDateTime getCreatedAt(){return createdAt;} public void setCreatedAt(LocalDateTime v){createdAt=v;}
}
