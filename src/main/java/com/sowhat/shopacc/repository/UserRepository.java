package com.sowhat.shopacc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sowhat.shopacc.domain.User;

@Repository
public interface UserRepository  extends JpaRepository<User, Long>{

}
