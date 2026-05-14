package com.example.reward.service;

import java.time.Month;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.reward.dto.CustomerRewardDto;
import com.example.reward.dto.MonthlyRewardDto;
import com.example.reward.model.CustomerTransaction;
import com.example.reward.repo.TransactionRepo;

@Service
public class RewardCalcService {
	private final TransactionRepo transactionRepository;

    public RewardCalcService(TransactionRepo transactionRepository) {
		this.transactionRepository = transactionRepository;
	}

	public List<CustomerRewardDto> calculateRewards() {

        List<CustomerTransaction> transactions = transactionRepository.findAll();

        Map<Long, List<CustomerTransaction>> customerTransactions =
                transactions.stream()
                        .collect(Collectors.groupingBy(CustomerTransaction::getCustomerId));

        List<CustomerRewardDto> result = new ArrayList<>();

        for (Map.Entry<Long, List<CustomerTransaction>> entry : customerTransactions.entrySet()) {

            List<CustomerTransaction> customerTxns = entry.getValue();

            String customerName = customerTxns.get(0).getCustomerName();

            Map<Month, Integer> monthlyPoints = new HashMap<>();

            for (CustomerTransaction txn : customerTxns) {

                int points = calculatePoints(txn.getAmount());

                Month month = txn.getTransactionDate().getMonth();

                monthlyPoints.put(
                        month,
                        monthlyPoints.getOrDefault(month, 0) + points
                );
            }

            List<MonthlyRewardDto> monthlyRewardDtos =
                    monthlyPoints.entrySet()
                            .stream()
                            .map(e -> new MonthlyRewardDto(
                                    e.getKey().name(),
                                    e.getValue()
                            ))
                            .toList();

            int total = monthlyPoints.values()
                    .stream()
                    .mapToInt(Integer::intValue)
                    .sum();

            
           result.add(new CustomerRewardDto(entry.getKey(), customerName, monthlyRewardDtos, total));
           
//            .customerId(entry.getKey())
//                            .customerName(customerName)
//                            .monthlyRewards(monthlyRewardDtos)
//                            .totalPoints(total)
//                            .build()
//            );
        }

        return result;
    }

    private int calculatePoints(Double amount) {

        int points = 0;

        if (amount > 100) {
            points += (int)((amount - 100) * 2);
            points += 50;
        } else if (amount > 50) {
            points += (int)(amount - 50);
        }

        return points;
    }
}
