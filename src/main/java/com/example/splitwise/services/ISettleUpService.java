package com.example.splitwise.services;

import com.example.splitwise.dto.BalanceDTO;
import com.example.splitwise.models.Split;

import java.util.List;

public interface ISettleUpService {

    List<BalanceDTO> settleUpUser(Long userId);

    List<BalanceDTO> settleUpGroup(Long groupId);

    List<BalanceDTO> getTransactionsToSettle(List<Split> splits);


}