package com.ps040.maintenance;
import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
@SpringBootApplication @EnableDiscoveryClient 
public class MaintenanceServiceApplication{
	public static void main(String[]a){
		SpringApplication.run(MaintenanceServiceApplication.class,a);
		}
	}
