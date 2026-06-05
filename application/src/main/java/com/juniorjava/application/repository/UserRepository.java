package com.juniorjava.application.repository;

import com.juniorjava.application.models.UsersModel;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<UsersModel, String> {
    List<UsersModel> findByNikContaining(String nik);
    List<UsersModel> findByFullNameContainingIgnoreCase(String fullName);
    List<UsersModel> findByNikContainingOrFullNameContainingIgnoreCase(String nik, String fullName);
}
    

