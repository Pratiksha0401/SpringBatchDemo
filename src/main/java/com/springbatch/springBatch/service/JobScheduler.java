package com.springbatch.springBatch.service;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.io.File;
import java.util.Date;
@Component
public class JobScheduler {

    @Autowired
    private JobLauncher jobLauncher;

    @Autowired
    private Job job;

    @Scheduled(cron = "0 */1 * * * *")
    public void runBatchJob() {

        File folder = new File("uploads/");
        File[] files = folder.listFiles((dir, name) -> name.endsWith(".csv"));

        if (files == null || files.length == 0) {
            System.out.println("No files found");
            return;
        }

        for (File file : files) {

            try {
                System.out.println("Processing file: " + file.getName());

                JobParameters params = new JobParametersBuilder()
                        .addString("filePath", file.getAbsolutePath())
                        .addLong("time", System.currentTimeMillis())
                        .toJobParameters();

                // ✅ Capture job execution
                JobExecution execution = jobLauncher.run(job, params);

                // ✅ Wait until job finishes
                while (execution.isRunning()) {
                    Thread.sleep(1000);
                }

                // ✅ Move based on status
                if (execution.getStatus().isUnsuccessful()) {
                    moveFile(file, "uploads/failed/");
                    System.out.println("Moved to FAILED: " + file.getName());
                } else {
                    moveFile(file, "uploads/processed/");
                    System.out.println("Moved to PROCESSED: " + file.getName());
                }

            } catch (Exception e) {
                e.printStackTrace();
                moveFile(file, "uploads/failed/");
            }
        }
    }

    // ✅ Utility method to move file
    private void moveFile(File file, String targetDirPath) {

        File targetDir = new File(targetDirPath);
        if (!targetDir.exists()) {
            targetDir.mkdirs();
        }

        File destFile = new File(targetDir, file.getName());

        try {
            java.nio.file.Files.move(
                    file.toPath(),
                    destFile.toPath(),
                    java.nio.file.StandardCopyOption.REPLACE_EXISTING
            );
        } catch (Exception e) {
            System.out.println("Failed to move file: " + file.getName());
            e.printStackTrace();
        }
    }
}