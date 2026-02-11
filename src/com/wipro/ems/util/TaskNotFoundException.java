package com.wipro.ems.util; 
public class TaskNotFoundException extends Exception { 
public TaskNotFoundException() { 
super("Task ID does not exist in the system"); 
} 
public TaskNotFoundException(String taskId) { 
super("Task with ID " + taskId + " not found"); 
    } 
 
}