package com.rental.vehiclerental.entity;
import jakarta.persistence.*;
@Entity @Table(name="vehicle_images")
public class VehicleImage {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) @JoinColumn(name="vehicle_id") private Vehicle vehicle;
 @Column(nullable=false,length=500) private String imageUrl;
 @Column(nullable=false) private boolean primaryImage=false;
 @Column(nullable=false) private int displayOrder=0;
 public Long getId(){return id;} public void setId(Long v){id=v;} public Vehicle getVehicle(){return vehicle;} public void setVehicle(Vehicle v){vehicle=v;}
 public String getImageUrl(){return imageUrl;} public void setImageUrl(String v){imageUrl=v;} public boolean isPrimaryImage(){return primaryImage;} public void setPrimaryImage(boolean v){primaryImage=v;} public int getDisplayOrder(){return displayOrder;} public void setDisplayOrder(int v){displayOrder=v;}
}
