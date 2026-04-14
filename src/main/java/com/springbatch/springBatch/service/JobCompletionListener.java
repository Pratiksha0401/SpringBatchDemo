package com.springbatch.springBatch.service;

import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobExecutionListener;
import org.springframework.stereotype.Component;

import java.io.File;

@Component
public class JobCompletionListener implements JobExecutionListener {

    @Override
    public void afterJob(JobExecution jobExecution) {

        if (jobExecution.getStatus().isUnsuccessful()) {
            System.out.println("Job failed. Not moving file.");
            return;
        }

        String filePath = jobExecution.getJobParameters().getString("filePath");

        File file = new File(filePath);

        File processedDir = new File("uploads/processed/");
        if (!processedDir.exists()) {
            processedDir.mkdirs();
        }

        File destFile = new File(processedDir, file.getName());

        boolean success = file.renameTo(destFile);

        if (success) {
            System.out.println("File moved to processed: " + destFile.getAbsolutePath());
        } else {
            System.out.println("Failed to move file: " + file.getName());
        }
    }
}
