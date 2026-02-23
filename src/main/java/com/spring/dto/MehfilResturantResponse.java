package com.spring.dto;

public class MehfilResturantResponse {
	
	private Integer branchId;

	private String branchName;

	private String branchAddress;

	private Double branchYearsProfit;

	private Double branchsRating;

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

	

}
