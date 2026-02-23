package com.spring.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

//import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.spring.dto.MehfilResturantRequest;
import com.spring.dto.MehfilResturantResponse;
import com.spring.services.MehfilResturantService;





@RestController()

@RequestMapping("/mehfil/api")

public class MehfilResturantController {
	
	private MehfilResturantService mehfilResturantService;
	

 public MehfilResturantController(MehfilResturantService mehfilResturantService) {
		this.mehfilResturantService = mehfilResturantService;
	}
@PostMapping("/saveData")
	public ResponseEntity<MehfilResturantResponse> saveData(MehfilResturantRequest request) {
		MehfilResturantResponse Data = mehfilResturantService.saveData(request);
		return new ResponseEntity<MehfilResturantResponse>(Data,HttpStatus.ACCEPTED);
		
	}
 @GetMapping("/getData")
 public ResponseEntity<MehfilResturantResponse>  getData(@RequestParam Integer branchId) {
	 MehfilResturantResponse data = mehfilResturantService.getData(branchId);
	 return new ResponseEntity<MehfilResturantResponse>(data,HttpStatus.GATEWAY_TIMEOUT);
 }
 
 @PutMapping("/upDatedData")
 public ResponseEntity<MehfilResturantResponse> upDatedData(@RequestBody MehfilResturantRequest request, @RequestParam Integer branchId) {
	 MehfilResturantResponse upDatedData = mehfilResturantService.upDatedData(request, branchId);
	 return new ResponseEntity<MehfilResturantResponse>(upDatedData,HttpStatus.ACCEPTED);
	}
 
 @DeleteMapping("/deleteId")
 public ResponseEntity<MehfilResturantResponse> deleteId(@RequestParam Integer branchId) {
	 MehfilResturantResponse deleteId = mehfilResturantService.deleteId(branchId);
	 return new ResponseEntity<MehfilResturantResponse>(deleteId,HttpStatus.BAD_REQUEST); 
 }
 
 @GetMapping("/getAllData")
 public List<MehfilResturantResponse> getAllData() {
     return mehfilResturantService.getAllData();
 }

}
