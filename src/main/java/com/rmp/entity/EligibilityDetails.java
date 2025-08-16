package com.rmp.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;

import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table( name = "Eligblity_Details")
@Data
public class EligibilityDetails {
	@Id
   private Integer eligId;
   
   private String name;
   
   private String mobile;
   
   private String email;
   
   private Character gender;
   
   private Long ssn;
   
   private String planeName;
   
   private String planeStatus;
   
   private  LocalDate startDate;
   
   private LocalDate endDate;
   
   private LocalDate createdDate;
   
   private LocalDate updatedDate;
   
   private String createdBy;
   
   private String updatedBy;
   
   
   
   
}
