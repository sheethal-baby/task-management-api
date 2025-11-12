package com.example.taskmanagementapi.controller;

import java.awt.List;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.taskmanagementapi.Dto.TaskDto;

import io.swagger.v3.oas.annotations.Operation;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
	private Map <Integer,TaskDto> taskDb = new HashMap<>();
	private int taskIdCounter = 1;
	@Operation (summary = "create new task")
	@PostMapping(value ="/create")
	public ResponseEntity<TaskDto> createTask(@RequestBody TaskDto request){

		
		int id = taskIdCounter++;
		if(request.getStatus().isEmpty() || request.getStatus() == null) {
			request.setStatus("pending");
			
		}
		taskDb.put(id, request);
		return ResponseEntity.ok(request);
	}
	
	@Operation(summary = "get all task by id")
	@GetMapping("/{id}")
	
	public ResponseEntity<TaskDto> getTask (@PathVariable int id){
		
		TaskDto tsk = taskDb.get(id);
		if(tsk == null) {
			return ResponseEntity.notFound().build();
		}else {
			return ResponseEntity.ok(tsk);
		}
	}
	

	@Operation(summary = "update task by id")
	@PutMapping(value = "/{id}/status")
	public ResponseEntity<TaskDto> updateStatus(@PathVariable("id") int id, @RequestParam String status){
		TaskDto task = taskDb.get(id);
		if(task == null) {
			return ResponseEntity.notFound().build();
		}
		task.setStatus(status);
		return ResponseEntity.ok(task);
	}
	@Operation(summary = "get all task ")
	@GetMapping(value = "/getList")
	public ResponseEntity<Map<Integer, TaskDto>> getAllTask(){
		
		if(taskDb == null) {
			return ResponseEntity.notFound().build();
		}
		
		return ResponseEntity.ok(taskDb);
	}
	
	
	

}
