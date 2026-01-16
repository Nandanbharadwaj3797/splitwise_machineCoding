package com.example.splitwise.services;


import com.example.splitwise.models.ExpenseGroup;
import com.example.splitwise.models.User;
import com.example.splitwise.repositories.ExpenseGroupRepository;
import com.example.splitwise.repositories.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class GroupService implements IGroupService {

    private UserRepository userRepo;
    private ExpenseGroupRepository groupRepo;

    public GroupService(UserRepository userRepo, ExpenseGroupRepository groupRepo) {
        this.userRepo = userRepo;
        this.groupRepo = groupRepo;
    }

    @Override
    public ExpenseGroup createGroup(String name, Long creatorId, List<Long> memberIds) {
        User owner = userRepo.findById(creatorId).orElseThrow(() -> new RuntimeException("User not found"));

        List<User> members = userRepo.findAllById(memberIds);

        members.add(owner);

        ExpenseGroup group = ExpenseGroup.builder()
                .name(name)
                .owner(owner)
                .members(members)
                .build();

        return groupRepo.save(group);
    }

    @Override
    public ExpenseGroup addMember(Long groupId, Long creatorId, Long userId) {
        ExpenseGroup group = groupRepo.findById(groupId).orElseThrow(() -> new RuntimeException("Group not found"));
        if (!group.getOwner().getId().equals(creatorId)) {
            throw new RuntimeException("Only the group creator can add members.");
        }

        User user = userRepo.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        group.getMembers().add(user);
        return groupRepo.save(group);
    }

    @Override
    public ExpenseGroup removeMember(Long groupId, Long creatorId, Long userId) {
        ExpenseGroup group = groupRepo.findById(groupId).orElseThrow(() -> new RuntimeException("Group not found"));
        if (!group.getOwner().getId().equals(creatorId)) {
            throw new RuntimeException("Only the group creator can add members.");
        }

        group.setMembers(group.getMembers().stream()
                .filter(u -> !u.getId().equals(userId))
                .collect(Collectors.toList()));

        return groupRepo.save(group);

    }

    @Override
    public ExpenseGroup getGroup(Long groupId) {
        return groupRepo.findById(groupId).orElseThrow(() -> new RuntimeException("Group not found"));
    }
}