package com.example.job.models;



import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Data;
import java.util.*;

@Data
@Entity
public class jobseekerdb {
    @Id
    @GeneratedValue
    Integer jobseekerid;

    String jobseekername;
    String jobseekeremail;
    String jobexper;

    @OneToMany(mappedBy="jobseeker")
    private List<applicationdb> app;

}
