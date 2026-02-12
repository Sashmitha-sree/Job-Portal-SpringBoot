package com.example.job.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.job.models.applicationdb;

public interface applicationRepo extends JpaRepository<applicationdb, Integer>{
     List<applicationdb> findByJob_Jobid(Integer jobid);

    List<applicationdb> findByJobseeker_Jobseekerid(Integer jobseekerid);
}
