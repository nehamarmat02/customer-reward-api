package com.example.reward.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.reward.dto.CustomerRewardDto;
import com.example.reward.service.RewardCalcService;

@RestController
@RequestMapping("/reward/calculate")
public class RewardController {
	
	private final RewardCalcService service;
	
	public RewardController(RewardCalcService service) {
		this.service = service;
	}
	
	@GetMapping
    public List<CustomerRewardDto> getRewards() {
        return service.calculateRewards();
    }

}
