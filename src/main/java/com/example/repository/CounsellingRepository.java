package com.example.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.entity.Counselling;

@Repository
public interface CounsellingRepository extends JpaRepository<Counselling, Integer> {

}
