package com.student.LMS.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.student.LMS.Model.User;

public interface UserRepository extends JpaRepository<User , Long>{
	User findByUserName(String username);
}
