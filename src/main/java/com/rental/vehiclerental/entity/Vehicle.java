package com.rental.vehiclerental.entity;
import jakarta.persistence.*;
@Entity @Table(name="vehicles")
public class Vehicle {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) @JoinColumn(name="owner_id") private User owner;
 @Column(nullable=false,length=30) private String type;
 @Column(nullable=false,length=80) private String brand;
 @Column(nullable=false,length=80) private String model;
 @Column(nullable=false,unique=true,length=40) private String registrationNo;
 @Column(length=30) private String fuelType;
 private Integer seatingCapacity;
 @Column(nullable=false) private double pricePerDay;
 @Column(length=120) private String location;
 @Column(length=2000) private String description;
 @Column(nullable=false,length=30) private String status="PENDING";
 @Column(nullable=false) private boolean verified=false;
 private double averageRating=0;
 private long reviewCount=0;
 @Version private Long version;
 @Transient private String primaryImageUrl;
 public Long getId(){return id;} public void setId(Long v){id=v;} public User getOwner(){return owner;} public void setOwner(User v){owner=v;}
 public String getType(){return type;} public void setType(String v){type=v;} public String getBrand(){return brand;} public void setBrand(String v){brand=v;} public String getModel(){return model;} public void setModel(String v){model=v;}
 public String getRegistrationNo(){return registrationNo;} public void setRegistrationNo(String v){registrationNo=v;} public String getFuelType(){return fuelType;} public void setFuelType(String v){fuelType=v;}
 public Integer getSeatingCapacity(){return seatingCapacity;} public void setSeatingCapacity(Integer v){seatingCapacity=v;} public double getPricePerDay(){return pricePerDay;} public void setPricePerDay(double v){pricePerDay=v;}
 public String getLocation(){return location;} public void setLocation(String v){location=v;} public String getDescription(){return description;} public void setDescription(String v){description=v;}
 public String getStatus(){return status;} public void setStatus(String v){status=v;} public boolean isVerified(){return verified;} public void setVerified(boolean v){verified=v;}
 public double getAverageRating(){return averageRating;} public void setAverageRating(double v){averageRating=v;} public long getReviewCount(){return reviewCount;} public void setReviewCount(long v){reviewCount=v;}
 public Long getVersion(){return version;} public void setVersion(Long v){version=v;} public String getPrimaryImageUrl(){return primaryImageUrl;} public void setPrimaryImageUrl(String v){primaryImageUrl=v;} public String getDisplayName(){return brand+" "+model;}
}
