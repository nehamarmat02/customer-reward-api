package com.example.reward.dto;

public class MonthlyRewardDto {
	private String month;
	private int points;

	public String getMonth() {
		return month;
	}

	public void setMonth(String month) {
		this.month = month;
	}

	public int getPoints() {
		return points;
	}

	public void setPoints(int points) {
		this.points = points;
	}

	@Override
	public String toString() {
		return "MonthlyRewardDto [month=" + month + ", points=" + points + "]";
	}

	public MonthlyRewardDto(String month, int points) {
		super();
		this.month = month;
		this.points = points;
	}

	public MonthlyRewardDto() {
		super();
	}

}
