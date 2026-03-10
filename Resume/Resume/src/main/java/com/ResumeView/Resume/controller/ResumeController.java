package com.ResumeView.Resume.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.ResumeView.Resume.model.Resume;
import com.ResumeView.Resume.service.ResumeService;

import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;

import java.io.IOException;
import java.nio.file.*;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/resume")
public class ResumeController {

    @Autowired
    ResumeService service;

    @Value("${file.upload-dir}")
    private String uploadDir;

    // Submit Resume
    @PostMapping("/submit")
    public ResponseEntity<?> submitResume(
            @RequestParam String name,
            @RequestParam String email,
            @RequestParam String phone,
            @RequestParam String skills,
            @RequestParam MultipartFile file
    ) throws IOException {

        String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();

        Path path = Paths.get(uploadDir);

        if (!Files.exists(path)) {
            Files.createDirectories(path);
        }

        Files.copy(file.getInputStream(), path.resolve(fileName), StandardCopyOption.REPLACE_EXISTING);

        Resume resume = new Resume(name, email, phone, skills, fileName);

        service.saveResume(resume);

        return ResponseEntity.ok("Resume Submitted Successfully");
    }

    // Admin - get all resumes
    @GetMapping("/all")
    public List<Resume> getAll() {
        return service.getAll();
    }

    // View Resume
    @GetMapping("/view/{filename}")
    public ResponseEntity<Resource> viewResume(@PathVariable String filename) throws IOException {

        Path file = Paths.get(uploadDir).resolve(filename);

        Resource resource = new UrlResource(file.toUri());

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .body(resource);
    }

    // Download Resume
    @GetMapping("/download/{filename}")
    public ResponseEntity<Resource> downloadResume(@PathVariable String filename) throws IOException {

        Path file = Paths.get(uploadDir).resolve(filename);

        Resource resource = new UrlResource(file.toUri());

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + filename + "\"")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(resource);
    }
}