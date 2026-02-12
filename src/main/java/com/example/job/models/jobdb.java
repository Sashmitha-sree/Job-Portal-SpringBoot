package com.example.job.models;



import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Data
@Entity
public class jobdb {
    @Id
    @GeneratedValue
    Integer jobid;
    
    String jobtittle;
    String jobdes;
    String jobskills;
    String jobloc;

    @ManyToOne
    @JoinColumn(name="employerid")
    private employerdb employer;

}
