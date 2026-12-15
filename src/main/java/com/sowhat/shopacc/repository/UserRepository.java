package com.sowhat.shopacc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sowhat.shopacc.domain.User;
import java.util.List;


@Repository
public interface UserRepository  extends JpaRepository<User, Long>{
   User findByEmail(String email);
}
