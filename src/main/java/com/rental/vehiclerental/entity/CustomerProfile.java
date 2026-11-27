package com.rental.vehiclerental.entity;
import jakarta.persistence.*;
@Entity @Table(name="customer_profiles")
public class CustomerProfile {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @OneToOne(optional=false) @JoinColumn(name="user_id",unique=true) private User user;
 @Column(length=80) private String licenseNumber;
 @Column(length=500) private String address;
 public Long getId(){return id;} public void setId(Long v){id=v;} public User getUser(){return user;} public void setUser(User v){user=v;}
 public String getLicenseNumber(){return licenseNumber;} public void setLicenseNumber(String v){licenseNumber=v;} public String getAddress(){return address;} public void setAddress(String v){address=v;}
}
