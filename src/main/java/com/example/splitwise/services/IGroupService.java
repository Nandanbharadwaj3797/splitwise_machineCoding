package com.example.splitwise.services;

import com.example.splitwise.models.ExpenseGroup;

import java.util.List;

public interface IGroupService {

    ExpenseGroup createGroup(String name, Long creatorId, List<Long> memberIds);

    ExpenseGroup addMember(Long groupId, Long creatorId, Long userId);

    ExpenseGroup removeMember(Long groupId, Long creatorId, Long userId);

    ExpenseGroup getGroup(Long groupId);

}