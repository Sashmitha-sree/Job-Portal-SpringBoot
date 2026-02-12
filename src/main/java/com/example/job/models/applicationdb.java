package com.example.job.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Data
@Entity
public class applicationdb {
    @Id
    @GeneratedValue
    Integer appid;
    String status;

    @ManyToOne
    @JoinColumn(name="jobid")
    private jobdb job;

    @ManyToOne
    @JoinColumn(name="Jobseekerid")
    private jobseekerdb jobseeker;

    
}
