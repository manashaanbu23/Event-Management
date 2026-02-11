package com.wipro.ems.entity; 
 
public class Task { 
 
    private String taskId; 
    private String eventId; 
    private String taskName; 
    private String assignedStaffId; 
    private String status; 
    private int estimatedHours; 
 
    public Task() { 
    } 
 
    public Task(String taskId, String eventId, String taskName, 
                String assignedStaffId, String status, int estimatedHours) { 
        this.taskId = taskId; 
this.eventId = eventId; 
this.taskName = taskName; 
this.assignedStaffId = assignedStaffId; 
this.status = status; 
this.estimatedHours = estimatedHours; 
} 
public String getTaskId() { 
return taskId; 
} 
public void setTaskId(String taskId) { 
this.taskId = taskId; 
} 
public String getEventId() { 
return eventId; 
} 
public void setEventId(String eventId) { 
this.eventId = eventId; 
} 
public String getTaskName() { 
return taskName; 
} 
public void setTaskName(String taskName) { 
this.taskName = taskName; 
} 
public String getAssignedStaffId() { 
return assignedStaffId; 
} 
public void setAssignedStaffId(String assignedStaffId) { 
this.assignedStaffId = assignedStaffId; 
} 
public String getStatus() { 
return status; 
} 
    public void setStatus(String status) { 
        this.status = status; 
    } 
 
    public int getEstimatedHours() { 
        return estimatedHours; 
    } 
 
    public void setEstimatedHours(int estimatedHours) { 
        this.estimatedHours = estimatedHours; 
    } 
}