package com.work.hospitalManagement;

import com.work.hospitalManagement.exception.CustomException;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class HospitalManagementApplication {

	public static void main(String[] args) {
        SpringApplication.run(HospitalManagementApplication.class, args);
	}

	private static void method() throws CustomException {
		throw new CustomException("Custom exception is called");
	}
}
