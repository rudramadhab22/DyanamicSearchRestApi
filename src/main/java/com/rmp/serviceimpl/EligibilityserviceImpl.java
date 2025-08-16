package com.rmp.serviceimpl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;

import com.rmp.repo.EligibilityRepo;
import com.rmp.request.SearchRequest;
import com.rmp.response.SearchReponse;
import com.rmp.service.EligibilityService;

import jakarta.servlet.http.HttpServletResponse;

public class EligibilityserviceImpl implements EligibilityService{
   @Autowired  
   private EligibilityRepo eligibilityRepo;
	@Override
	public List<String> getAllUniquePlans() {
		List<String>list=eligibilityRepo.findAll().stream().map(s->s.getPlaneName()).distinct().collect(Collectors.toList());
		return list;
	}

	@Override
	public List<String> getAllUniquePlanStatus() {
		List<String>list=eligibilityRepo.findAll().stream().map(s->s.getPlaneStatus()).distinct().collect(Collectors.toList());
		return list;
	}

	@Override
	public List<SearchReponse> searchDetails(SearchRequest request) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void generateExcel(HttpServletResponse response) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void generatePdf(HttpServletResponse response) {
		// TODO Auto-generated method stub
		
	}

}
