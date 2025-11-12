package com.example.taskmanagementapi.Dto;

import java.io.Serializable;

public class TaskDto implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String taskId;
	private String title;
	private String assignedTo;
	private String priority;
	private String status = "pending";
	public TaskDto() {
		super();
	}
	public String getTaskId() {
		return taskId;
	}
	public void setTaskId(String taskId) {
		this.taskId = taskId;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getAssignedTo() {
		return assignedTo;
	}
	public void setAssignedTo(String assignedTo) {
		this.assignedTo = assignedTo;
	}
	public String getPriority() {
		return priority;
	}
	public void setPriority(String priority) {
		this.priority = priority;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}

	
	

}
