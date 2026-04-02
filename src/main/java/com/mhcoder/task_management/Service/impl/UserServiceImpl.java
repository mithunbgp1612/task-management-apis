package com.mhcoder.task_management.Service.impl;

import com.mhcoder.task_management.Dto.UserDto;
import com.mhcoder.task_management.Reposistory.UserReposistory;
import com.mhcoder.task_management.Service.UserService;
import com.mhcoder.task_management.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Repository
public class UserServiceImpl implements UserService {

    @Autowired
    UserReposistory userReposistory;

    @Override
    public List<UserDto> getAllUser() {

        List<User> users=userReposistory.findAll();

        List<UserDto> userDtoList=users
                .stream()
                .map(user -> new UserDto(
                        user.getId(),
                        user.getName(),
                        user.getEmail(),
                        user.getPassword())).toList();

        return userDtoList;
    }

    @Override
    public User registerUser(User user) {
        return userReposistory.save(user);

    }

    @Override
    public User getByIdUser(Long id) {
        return userReposistory.findById(id)
                .orElseThrow(() -> new RuntimeException("User id not found"));
    }
}
