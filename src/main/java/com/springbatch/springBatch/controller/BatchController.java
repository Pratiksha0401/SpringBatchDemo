package com.springbatch.springBatch.controller;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;

@RestController
@RequestMapping("/batch")
public class BatchController {

    @Value("${file.upload.dir}")
    private String uploadDir;

    @Autowired
    private JobLauncher jobLauncher;

    @Autowired
    private Job job;

    @PostMapping("/upload")
    public ResponseEntity<String> uploadFile(@RequestParam("file") MultipartFile file) {

        try {
            // Validate
            if (file.isEmpty()) {
                return ResponseEntity.badRequest().body("Empty file");
            }

            if (!file.getOriginalFilename().endsWith(".csv")) {
                return ResponseEntity.badRequest().body("Only CSV allowed");
            }

            // Convert to absolute path
            File dir = new File(uploadDir);
            String absolutePath = dir.getAbsolutePath();

            if (!dir.exists()) {
                dir.mkdirs();
            }

            // Save file
            String filePath = absolutePath + File.separator +
                    System.currentTimeMillis() + "_" + file.getOriginalFilename();

            File dest = new File(filePath);
            file.transferTo(dest);

            // Header validation
            BufferedReader br = new BufferedReader(new FileReader(dest));
            String header = br.readLine();
            if (!"id,name,email".equals(header)) {
                dest.delete();
                return ResponseEntity.badRequest().body("Invalid header");
            }

            // Pass SAME path to batch
            JobParameters params = new JobParametersBuilder()
                    .addString("filePath", filePath)  // 🔥 SAME PATH
                    .addLong("time", System.currentTimeMillis())
                    .toJobParameters();

            jobLauncher.run(job, params);

            return ResponseEntity.ok("File uploaded & batch started");

        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }

    @PostMapping("/run")
    public String runJob() throws Exception {

        JobParameters params = new JobParametersBuilder()
                .addString("filePath", "uploads/employees.csv")
                .addLong("time", System.currentTimeMillis())
                .toJobParameters();

        jobLauncher.run(job, params);

        return "Job started!";
    }
}
