package com.example.demo;

import com.example.demo.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TaskCliApplication implements CommandLineRunner {

	@Autowired
	TaskService taskService;

	public static void main(String[] args) {
		SpringApplication springApp = new SpringApplication(TaskCliApplication.class);
		springApp.setWebApplicationType(WebApplicationType.NONE);
		springApp.run(args);
	}


	@Override
	public void run(String[] args) throws Exception {

		if(args.length == 0) {
			System.out.println("No commands present");
			return;
		}

		String command = args[0].toLowerCase();
		switch (command) {
			case "add" -> {
				if (args.length < 2) {
					System.out.println("Add: Task description not present");
				} else {
					taskService.add(args[1]);
				}
			}
			case "update" -> {
				if (args.length < 3) {
					System.out.println("Update: Task description or id not present");
				} else {
					taskService.update(Integer.parseInt(args[1]), args[2]);
				}
			}
			case "delete" -> {
				if(args.length < 2) {
					System.out.println("Delete: Task id not present");
				} else {
					taskService.delete(Integer.parseInt(args[1]));
				}
			}

			case "mark-in-progress" -> {taskService.updateStatus(Integer.parseInt(args[1]), "IN_PROGRESS");}
			case "mark-done" -> {taskService.updateStatus(Integer.parseInt(args[1]), "DONE");}
			case "list" -> {
				if(args.length == 1) {
					taskService.listAll();
				} else {
					taskService.listByStatus(args[1].toUpperCase());
				}
			}
			default -> System.out.println("Unknown command: " + command);

		}
	}
}
