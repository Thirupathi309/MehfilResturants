package com.spring.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.spring.dto.MehfilResturantRequest;
import com.spring.dto.MehfilResturantResponse;

@Service
public interface MehfilResturantService {
	
	public MehfilResturantResponse  saveData(MehfilResturantRequest request);
	
	public MehfilResturantResponse  getData(Integer branchId);
	
	public MehfilResturantResponse upDatedData(MehfilResturantRequest request,Integer branchId);
	
	public MehfilResturantResponse  deleteId(Integer branchId);
	
    public 	List<MehfilResturantResponse> getAllData();

	
	
}
