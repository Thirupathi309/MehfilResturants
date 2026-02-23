package com.spring.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.spring.dao.MehfilResturant;
import com.spring.dto.MehfilResturantRequest;
import com.spring.dto.MehfilResturantResponse;
import com.spring.repo.MehfilResturantRepo;

@Service
public class MehfilResturantImp implements MehfilResturantService {

	private final MehfilResturantRepo mehfilResturantRepo;

	public MehfilResturantImp(MehfilResturantRepo mehfilResturantRepo) {
		this.mehfilResturantRepo = mehfilResturantRepo;
	}

	@Override
	public MehfilResturantResponse saveData(MehfilResturantRequest request) {

		MehfilResturant m = new MehfilResturant();
		BeanUtils.copyProperties(request, m);

		MehfilResturant save = mehfilResturantRepo.save(m);
		MehfilResturantResponse Response = new MehfilResturantResponse();
		BeanUtils.copyProperties(save, Response);
		return Response;

	}

	@Override
	public MehfilResturantResponse getData(Integer branchId) {
		Optional<MehfilResturant> byId = mehfilResturantRepo.findById(branchId);
		if (byId.isPresent()) {
			MehfilResturant mehfilResturant = byId.get();
			MehfilResturantResponse mehfilResturantResponse = new MehfilResturantResponse();
			BeanUtils.copyProperties(mehfilResturant, mehfilResturantResponse);
			return mehfilResturantResponse;

		} else {

			return null;
		}
	}
	@Override
	public MehfilResturantResponse upDatedData(MehfilResturantRequest request,Integer branchId) {
		Optional<MehfilResturant> byId = mehfilResturantRepo.findById(branchId);
		
		
		if(byId.isPresent()) {
			MehfilResturant mehfilResturant = byId.get();
			
			if(request.getBranchAddress()!=null && !(request.getBranchAddress().isEmpty())) {
				mehfilResturant.setBranchAddress(request.getBranchAddress());
			}
			
			if(request.getBranchName()!=null && !(request.getBranchName()).isEmpty()) {
				mehfilResturant.setBranchName(request.getBranchName());
			}
			
			if(request.getBranchsRating()!=null) {
                mehfilResturant.setBranchsRating(request.getBranchsRating());
			}
			
			if(request.getBranchYearsProfit()!=null) {
				mehfilResturant.setBranchYearsProfit(request.getBranchYearsProfit());
			}
			
			
			mehfilResturantRepo.save(mehfilResturant);
			MehfilResturantResponse mr = new MehfilResturantResponse();
			BeanUtils.copyProperties(mehfilResturant, mr);
			return mr;
		}else {
		return null;
	}
	}

	@Override
	public MehfilResturantResponse deleteId(Integer branchId) {
		Optional<MehfilResturant> byId = mehfilResturantRepo.findById(branchId);
		if(byId.isPresent()) {
			MehfilResturant mehfilResturant = byId.get();
			mehfilResturantRepo.delete(mehfilResturant);
			
			
			MehfilResturantResponse mehfilResturantResponse = new MehfilResturantResponse();
			BeanUtils.copyProperties(mehfilResturant, mehfilResturantResponse);
			return mehfilResturantResponse;
		} else {
		return null;
	}
	}

	@Override
	public List<MehfilResturantResponse> getAllData() {
		List<MehfilResturant> all = mehfilResturantRepo.findAll();
		
	List<MehfilResturantResponse> arrayList = new ArrayList<>();
	
	for(MehfilResturant m:all) {
		MehfilResturantResponse mehfilResturantResponse = new MehfilResturantResponse();
		BeanUtils.copyProperties(m, mehfilResturantResponse);
		arrayList.add(mehfilResturantResponse);
	}

		return arrayList;
	}
}
	

	
	
