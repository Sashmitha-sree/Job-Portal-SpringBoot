package com.example.job.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.job.repository.applicationRepo;
import com.example.job.models.*;
import com.example.job.repository.jobRepo;
import com.example.job.repository.jobseekerRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class applicationSer {

    private final applicationRepo apprepo;
    private final jobRepo jobrepo;
    private final jobseekerRepo jobseekerrepo;

    // APPLY JOB (create)
    public applicationdb apply(Integer jobId, Integer jobseekerId, applicationdb db) {

        jobdb job = jobrepo.findById(jobId).orElse(null);
        jobseekerdb seeker = jobseekerrepo.findById(jobseekerId).orElse(null);

        if (job == null || seeker == null) return null;

        db.setJob(job);
        db.setJobseeker(seeker);

        return apprepo.save(db);
    }

    public List<applicationdb> getAll() {
        return apprepo.findAll();
    }

    public applicationdb getById(Integer id) {
        return apprepo.findById(id).orElse(null);
    }

    public applicationdb updateStatus(Integer id, applicationdb newData) {
        applicationdb old = apprepo.findById(id).orElse(null);
        if (old == null) return null;

        old.setStatus(newData.getStatus());
        return apprepo.save(old);
    }

    public String delete(Integer id) {
        if (!apprepo.existsById(id)) return "Application not found";
        apprepo.deleteById(id);
        return "Application deleted successfully";
    }

    public List<applicationdb> getByJob(Integer jobId) {
        return apprepo.findByJob_Jobid(jobId);
    }

    public List<applicationdb> getByJobSeeker(Integer jobseekerId) {
        return apprepo.findByJobseeker_Jobseekerid(jobseekerId);
    }
}
