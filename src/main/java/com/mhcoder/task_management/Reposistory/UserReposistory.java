package com.mhcoder.task_management.Reposistory;

import com.mhcoder.task_management.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserReposistory extends JpaRepository<User,Long> {
    User findByEmail(String email);

}
