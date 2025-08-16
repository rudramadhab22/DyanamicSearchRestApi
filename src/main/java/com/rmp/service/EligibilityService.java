package com.rmp.service;

import java.util.List;

import com.rmp.request.SearchRequest;
import com.rmp.response.SearchReponse;

import jakarta.servlet.http.HttpServletResponse;

public interface EligibilityService {
	
	public List<String>getAllUniquePlans();
	
	public List<String>getAllUniquePlanStatus();
	
	public List<SearchReponse>searchDetails(SearchRequest  request);

	public void generateExcel(HttpServletResponse response);
	
	public void generatePdf(HttpServletResponse response);
	
	
}
