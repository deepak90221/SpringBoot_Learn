package com.ResumeView.Resume.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ResumeView.Resume.model.Resume;

public interface ResumeRepository extends JpaRepository<Resume, Long>{

}
