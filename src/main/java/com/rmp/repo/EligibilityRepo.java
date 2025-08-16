package com.rmp.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rmp.entity.EligibilityDetails;

public interface EligibilityRepo extends JpaRepository<EligibilityDetails, Integer> {

}
