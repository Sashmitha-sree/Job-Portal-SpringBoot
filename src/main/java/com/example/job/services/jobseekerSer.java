package com.example.job.services;

import java.util.List;


import org.springframework.stereotype.Service;

import com.example.job.models.jobseekerdb;
import com.example.job.repository.jobseekerRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class jobseekerSer {

    private final jobseekerRepo jobseekerrepo;

    public jobseekerdb insert(jobseekerdb db) {
        return jobseekerrepo.save(db);
    }

    public List<jobseekerdb> getAll() {
        return jobseekerrepo.findAll();
    }

    public jobseekerdb getById(Integer id) {
        return jobseekerrepo.findById(id).orElse(null);
    }

    public jobseekerdb update(Integer id, jobseekerdb newData) {
        jobseekerdb old = jobseekerrepo.findById(id).orElse(null);
        if (old == null) return null;

        old.setJobseekername(newData.getJobseekername());
        old.setJobseekeremail(newData.getJobseekeremail());
        old.setJobexper(newData.getJobexper());

        return jobseekerrepo.save(old);
    }

    public String delete(Integer id) {
        if (!jobseekerrepo.existsById(id)) return "JobSeeker not found";
        jobseekerrepo.deleteById(id);
        return "JobSeeker deleted successfully";
    }

    public List<jobseekerdb> getByName(String name) {
        return jobseekerrepo.findByJobseekername(name);
    }

    public List<jobseekerdb> getByEmail(String email) {
        return jobseekerrepo.findByJobseekeremail(email);
    }
}
