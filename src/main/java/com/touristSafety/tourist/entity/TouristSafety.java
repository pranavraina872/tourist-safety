package com.touristSafety.tourist.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
@Entity
@Data
public class TouristSafety {
    private String TouristName;
    private String TouristLocation;
    private  Double Latitude;
    private  Double Longitude;
    private String IssueType;
    private LocalDateTime IssueDate;
    private String TouristEmail;
    private String TouristPhone;
    private String TouristAddress;
    private String BloodGroup;
    private String Status;
    private Boolean sosfeature;

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
  @PreUpdate
public void preUpdate() {
  IssueDate=LocalDateTime.now();}
}