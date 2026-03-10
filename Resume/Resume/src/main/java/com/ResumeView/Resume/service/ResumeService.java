package com.ResumeView.Resume.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ResumeView.Resume.model.Resume;
import com.ResumeView.Resume.repository.ResumeRepository;

import java.util.List;

@Service
public class ResumeService {

    @Autowired
    ResumeRepository repo;

    public Resume saveResume(Resume resume){
        return repo.save(resume);
    }

    public List<Resume> getAll(){
        return repo.findAll();
    }

    public Resume getById(Long id){
        return repo.findById(id).orElse(null);
    }
}