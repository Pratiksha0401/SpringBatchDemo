package com.springbatch.springBatch;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class SpringBatchApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringBatchApplication.class, args);
	}

//	@Bean
//	public CommandLineRunner run(JobLauncher jobLauncher, Job job) {
//		return args -> {
//			JobParameters params = new JobParametersBuilder()
//					.addString("filePath", "uploads/employees.csv")
//					.addLong("time", System.currentTimeMillis())
//					.toJobParameters();
//
//			jobLauncher.run(job, params);
//		};
//	}
}
