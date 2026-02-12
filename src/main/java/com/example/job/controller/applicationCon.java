package com.example.job.controller;

import java.util.List;


import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.job.models.applicationdb;
import com.example.job.services.applicationSer;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/application")
@RequiredArgsConstructor
public class applicationCon {

    private final applicationSer appser;

    // APPLY JOB (CREATE)
    @PostMapping("/apply/{jobId}/{jobseekerId}")
    public applicationdb apply(@PathVariable Integer jobId,
                               @PathVariable Integer jobseekerId,
                               @RequestBody applicationdb db) {
        return appser.apply(jobId, jobseekerId, db);
    }

    // READ ALL
    @GetMapping("/get")
    public List<applicationdb> getAll() {
        return appser.getAll();
    }

    // READ BY ID
    @GetMapping("/get/{id}")
    public applicationdb getById(@PathVariable Integer id) {
        return appser.getById(id);
    }

    // UPDATE STATUS
    @PutMapping("/update/{id}")
    public applicationdb update(@PathVariable Integer id, @RequestBody applicationdb db) {
        return appser.updateStatus(id, db);
    }

    // DELETE
    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        return appser.delete(id);
    }

    // SEARCH
    @GetMapping("/get/job/{jobId}")
    public List<applicationdb> getByJob(@PathVariable Integer jobId) {
        return appser.getByJob(jobId);
    }

    @GetMapping("/get/jobseeker/{jobseekerId}")
    public List<applicationdb> getByJobSeeker(@PathVariable Integer jobseekerId) {
        return appser.getByJobSeeker(jobseekerId);
    }
}
