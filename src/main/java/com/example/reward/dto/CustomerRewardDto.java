package com.example.reward.dto;

import java.util.List;

public class CustomerRewardDto {

	private Long customerId;
	private String customerName;

	private List<MonthlyRewardDto> monthlyRewards;

	private int totalPoints;

	public Long getCustomerId() {
		return customerId;
	}

	public void setCustomerId(Long customerId) {
		this.customerId = customerId;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public List<MonthlyRewardDto> getMonthlyRewards() {
		return monthlyRewards;
	}

	public void setMonthlyRewards(List<MonthlyRewardDto> monthlyRewards) {
		this.monthlyRewards = monthlyRewards;
	}

	public int getTotalPoints() {
		return totalPoints;
	}

	public void setTotalPoints(int totalPoints) {
		this.totalPoints = totalPoints;
	}

	@Override
	public String toString() {
		return "CustomerRewardDto [customerId=" + customerId + ", customerName=" + customerName + ", monthlyRewards="
				+ monthlyRewards + ", totalPoints=" + totalPoints + "]";
	}

	public CustomerRewardDto(Long customerId, String customerName, List<MonthlyRewardDto> monthlyRewards,
			int totalPoints) {
		super();
		this.customerId = customerId;
		this.customerName = customerName;
		this.monthlyRewards = monthlyRewards;
		this.totalPoints = totalPoints;
	}

	public CustomerRewardDto() {
		super();
	}

}
