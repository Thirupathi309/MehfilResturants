package com.spring.dao;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
public class MehfilResturant {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	
	@Column(name="Id")
	private Integer branchId;
	
	@Column(name="Name")
	private String branchName;
	
	@Column(name="Address")
	private String branchAddress;
	
	
	@Column(name="YearsProfit")
	private Double branchYearsProfit;
	
	@Column(name="Rating")
	private Double branchsRating;

	@CreationTimestamp
	@Column(name="created_data" , updatable = false)
	private LocalDateTime createded;
	
	
	@CreationTimestamp
	@Column(name="updated_date", insertable = false)
	private LocalDateTime updateddate;


	public Integer getBranchId() {
		return branchId;
	}


	public void setBranchId(Integer branchId) {
		this.branchId = branchId;
	}


	public String getBranchName() {
		return branchName;
	}


	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}


	public String getBranchAddress() {
		return branchAddress;
	}


	public void setBranchAddress(String branchAddress) {
		this.branchAddress = branchAddress;
	}


	public Double getBranchYearsProfit() {
		return branchYearsProfit;
	}


	public void setBranchYearsProfit(Double branchYearsProfit) {
		this.branchYearsProfit = branchYearsProfit;
	}


	public Double getBranchsRating() {
		return branchsRating;
	}


	public void setBranchsRating(Double branchsRating) {
		this.branchsRating = branchsRating;
	}


	public LocalDateTime getCreateded() {
		return createded;
	}


	public void setCreateded(LocalDateTime createded) {
		this.createded = createded;
	}


	public LocalDateTime getUpdateddate() {
		return updateddate;
	}


	public void setUpdateddate(LocalDateTime updateddate) {
		this.updateddate = updateddate;
	}

	
	

	}

